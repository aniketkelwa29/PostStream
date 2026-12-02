
package com.PostStream.media.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CloudinaryStorageService implements MediaStorageService {

    private static final String UPLOAD_FOLDER = "poststream";

    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of(
            "image/jpeg",
            "image/png",
            "image/webp",
            "video/mp4",
            "video/quicktime",
            "video/webm"
    );

    private final Cloudinary cloudinary;

    @Override
    public String uploads(MultipartFile multipartFile) {
        validateFile(multipartFile);

        String contentType = multipartFile.getContentType()
                .toLowerCase(Locale.ROOT);

        String resourceType = contentType.startsWith("video/")
                ? "video"
                : "image";

        String publicId = UUID.randomUUID().toString();

        try {
            Map<?, ?> result = cloudinary.uploader().upload(
                    multipartFile.getBytes(),
                    ObjectUtils.asMap(
                            "resource_type", resourceType,
                            "folder", UPLOAD_FOLDER,
                            "public_id", publicId,
                            "overwrite", false
                    )
            );

            Object secureUrl = result.get("secure_url");

            if (secureUrl == null || secureUrl.toString().isBlank()) {
                throw new IllegalStateException(
                        "Cloudinary did not return a secure URL"
                );
            }

            return secureUrl.toString();

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to read the uploaded media file", e
            );
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to upload media to Cloudinary", e
            );
        }
    }

    @Override
    public void delete(String mediaUrl) {
        if (mediaUrl == null || mediaUrl.isBlank()) {
            throw new IllegalArgumentException(
                    "Media URL must not be null or blank"
            );
        }

        try {
            String path = java.net.URI.create(mediaUrl).getPath();

            if (path == null || !path.contains("/upload/")) {
                throw new IllegalArgumentException(
                        "Invalid Cloudinary media URL"
                );
            }

            String resourceType;

            if (path.contains("/video/upload/")) {
                resourceType = "video";
            } else if (path.contains("/image/upload/")) {
                resourceType = "image";
            } else {
                throw new IllegalArgumentException(
                        "Unsupported Cloudinary resource type"
                );
            }

            String publicId = path.substring(
                    path.indexOf("/upload/") + "/upload/".length()
            );

            // Remove the optional Cloudinary version, e.g. v123456/
            publicId = publicId.replaceFirst("^v\\d+/", "");

            // Remove the file extension
            int extensionIndex = publicId.lastIndexOf('.');
            if (extensionIndex != -1) {
                publicId = publicId.substring(0, extensionIndex);
            }

            // Only delete assets uploaded into our application folder
            if (!publicId.startsWith(UPLOAD_FOLDER + "/")) {
                throw new IllegalArgumentException(
                        "Media does not belong to the PostStream folder"
                );
            }

            Map<?, ?> result = cloudinary.uploader().destroy(
                    publicId,
                    ObjectUtils.asMap(
                            "resource_type", resourceType,
                            "invalidate", true
                    )
            );

            if (!"ok".equals(result.get("result"))
                    && !"not found".equals(result.get("result"))) {
                throw new IllegalStateException(
                        "Cloudinary could not delete the media"
                );
            }

        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException(
                    "Failed to delete media from Cloudinary", e
            );
        }
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException(
                    "Uploaded media file must not be empty"
            );
        }

        String contentType = file.getContentType();

        if (contentType == null
                || !ALLOWED_CONTENT_TYPES.contains(
                contentType.toLowerCase(Locale.ROOT))) {
            throw new IllegalArgumentException(
                    "Unsupported media type. Upload an allowed image or video."
            );
        }
    }
}
