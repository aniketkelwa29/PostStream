package com.PostStream.media.dto;

import com.PostStream.shared.validator.ValidMediaFile;

import jakarta.validation.constraints.NotNull;

import org.springframework.web.multipart.MultipartFile;

public class UploadMediaRequest {

    @NotNull(message = "Media file is required")
    @ValidMediaFile
    private MultipartFile file;

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}