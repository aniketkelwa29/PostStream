package com.PostStream.shared.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class MediaFileValidator
        implements ConstraintValidator<ValidMediaFile, MultipartFile> {

    private long maxSize;

    private Set<String> allowedTypes;

    private static final Map<String, String> EXTENSION_TYPES = Map.of(
            "jpg", "image/jpeg",
            "jpeg", "image/jpeg",
            "png", "image/png",
            "webp", "image/webp",
            "mp4", "video/mp4",
            "mov", "video/quicktime"
    );

    @Override
    public void initialize(ValidMediaFile annotation) {

        this.maxSize = annotation.maxSize();

        this.allowedTypes = Arrays.stream(annotation.allowedTypes())
                .map(type -> type.toLowerCase(Locale.ROOT))
                .collect(java.util.stream.Collectors.toUnmodifiableSet());
    }

    @Override
    public boolean isValid(
            MultipartFile file,
            ConstraintValidatorContext context) {

        // Allow null here; use @NotNull separately when required.
        if (file == null) {
            return true;
        }

        if (file.isEmpty()) {
            return reject(context, "File cannot be empty");
        }

        if (file.getSize() > maxSize) {
            return reject(context, "File size exceeds the allowed limit");
        }

        String contentType = file.getContentType();

        if (contentType == null ||
                !allowedTypes.contains(contentType.toLowerCase(Locale.ROOT))) {

            return reject(context, "Unsupported media type");
        }

        String filename = file.getOriginalFilename();

        if (filename == null || filename.isBlank()) {
            return reject(context, "Filename is required");
        }

        int dotIndex = filename.lastIndexOf('.');

        if (dotIndex <= 0 || dotIndex == filename.length() - 1) {
            return reject(context, "Invalid file extension");
        }

        String extension = filename.substring(dotIndex + 1)
                .toLowerCase(Locale.ROOT);

        String expectedType = EXTENSION_TYPES.get(extension);

        if (expectedType == null ||
                !expectedType.equalsIgnoreCase(contentType)) {

            return reject(context, "File extension and media type do not match");
        }

        return true;
    }

    private boolean reject(
            ConstraintValidatorContext context,
            String message) {

        context.disableDefaultConstraintViolation();

        context.buildConstraintViolationWithTemplate(message)
                .addConstraintViolation();

        return false;
    }
}