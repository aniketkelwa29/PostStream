package com.PostStream.media.service;

import com.cloudinary.Cloudinary;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class CloudinaryStorageService implements MediaStorageService {

    private final Cloudinary cloudinary;

    @Override
    public String upload(MultipartFile multipartFile) {
        return "";
    }

    @Override
    public void delete(String mediaUrl) {

    }
}