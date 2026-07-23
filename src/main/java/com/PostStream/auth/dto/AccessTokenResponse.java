package com.PostStream.auth.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data

public class AccessTokenResponse
{

    @JsonProperty("access_token")
    private String accessToken ;

    @JsonProperty("user_id")
    private Long userId;
}
