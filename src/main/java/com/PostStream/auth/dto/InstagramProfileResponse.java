package com.PostStream.auth.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class InstagramProfileResponse {

    private String id;
    @JsonProperty("username")
   private String userName;
}
