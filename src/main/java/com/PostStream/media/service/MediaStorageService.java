package com.PostStream.media.service;

import org.springframework.web.multipart.MultipartFile;

public interface MediaStorageService
{
    String uploads(MultipartFile multipartFile);
    void delete(String mediaUrl);
}
