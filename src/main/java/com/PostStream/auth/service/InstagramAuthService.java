package com.PostStream.auth.service;

import com.PostStream.auth.client.InstagramGraphClient;
import com.PostStream.auth.dto.AccessTokenResponse;
import com.PostStream.auth.dto.InstagramProfileResponse;
import com.PostStream.auth.dto.LongLivedTokenResponse;
import com.PostStream.auth.model.InstagramProperties;
import com.PostStream.auth.model.SocialAccount;
import com.PostStream.auth.repository.SocialAccountRepository;
import com.PostStream.logs.service.ActivityLogService;
import com.PostStream.posts.dto.Platform;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InstagramAuthService {
    private final ActivityLogService activityLogService;
    private final InstagramGraphClient instagramGraphClient;
    private final SocialAccountRepository socialAccountRepository;
    private final InstagramProperties properties;

    public String getAuthorizationUrl(String userId) {

        return UriComponentsBuilder
                .fromHttpUrl(properties.getAuthUrl())
                .queryParam(
                        "client_id",
                        properties.getClientId()
                )
                .queryParam(
                        "redirect_uri",
                        properties.getRedirectUri()
                )
                .queryParam(
                        "response_type",
                        "code"
                )
                .queryParam(
                        "scope",
                        properties.getScope()
                )
                .queryParam(
                        "state",
                        userId
                )
                .build()
                .toUriString();
    }
    public void connectInstagram(
            String code,
            String userId
    ) {

        AccessTokenResponse tokenResponse =
                instagramGraphClient
                        .exchangeAuthorizationCode(code);

        String accessToken =
                tokenResponse.getAccessToken();

        InstagramProfileResponse profile =
                instagramGraphClient
                        .getProfile(accessToken);

        SocialAccount account =
                socialAccountRepository
                        .findByUserIdAndPlatform(
                                userId,
                                Platform.INSTAGRAM
                        )
                        .orElseGet(SocialAccount::new);

        account.setUserId(userId);

        account.setPlatform(
                Platform.INSTAGRAM
        );

        account.setUserAccountId(
                profile.getId()
        );

        account.setUserName(
                profile.getUserName()
        );

        account.setAccessToken(
                accessToken
        );

        account.setConnected(true);

        socialAccountRepository.save(account);
    }

    public void refreshToken(String userId) {

        SocialAccount account =
                socialAccountRepository
                        .findByUserIdAndPlatform(
                                userId,
                                Platform.INSTAGRAM
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Instagram account is not connected"
                                )
                        );

        LongLivedTokenResponse response =
                instagramGraphClient
                        .refreshAccessToken(
                                account.getAccessToken()
                        );

        account.setAccessToken(
                response.getAccessToken()
        );

        if (response.getExpiresIn() != null) {

            account.setTokenExpiry(
                    LocalDateTime.now()
                            .plusSeconds(
                                    response.getExpiresIn()
                            )
            );
        }
        socialAccountRepository.save(account);
    }

    public SocialAccount getConnectedInstagramAccount(String userId)
    {
        SocialAccount account =     socialAccountRepository
                .findByUserIdAndPlatform(userId,Platform.INSTAGRAM)
                .orElseThrow(()->
                        new IllegalStateException("Instagram account is not connected"));

        if(!account.isConnected()){
            throw new IllegalArgumentException("Instagram account is disconnected");
        }

        if(account.getAccessToken() == null || account.getAccessToken().isBlank()){
            throw new IllegalArgumentException("Instagram access token is missing");
        }
        return account;
    }

}