package com.PostStream.media.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class MediaUploadResponse {
 private String message;
 private String mediaUrl;
}
