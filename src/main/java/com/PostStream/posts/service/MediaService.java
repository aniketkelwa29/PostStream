package com.PostStream.posts.service;

import com.PostStream.posts.validator.MediaValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class MediaService {

    @Autowired
    private MediaValidation validation;
    public String upload(MultipartFile file) throws IOException{
        validation.checkMediaValidity(file);

        String fileName = UUID.randomUUID() + file.getOriginalFilename();

        Path path = Paths.get("/uploads/" + fileName);

        Files.createDirectories(path.getParent());

            Files.write(path, file.getBytes());


        return "/uploads/" + fileName;
    }
}
