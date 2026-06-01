package com.PostStream.posts.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/media")
public class MediaController {
    @PostMapping("/media")
    public String upload(@RequestParam("file") MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID() + file.getOriginalFilename();

        Path path = Paths.get("/uploads/" + fileName);

        Files.write(path, file.getBytes());

        return "/uploads/" + fileName;
    }
}
