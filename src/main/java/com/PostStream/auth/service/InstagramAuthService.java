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
    public void connectInstagram(String code, String userId) {
        AccessTokenResponse shortLivedToken =
                instagramGraphClient.exchangeAuthorizationCode(code);

        if (shortLivedToken == null
                || shortLivedToken.getAccessToken() == null
                || shortLivedToken.getAccessToken().isBlank()) {
            throw new IllegalStateException("Instagram did not return an access token");
        }

        LongLivedTokenResponse longLivedToken =
                instagramGraphClient.exchangeForLongLivedToken(
                        shortLivedToken.getAccessToken()
                );

        LocalDateTime tokenExpiry = calculateTokenExpiry(longLivedToken);
        String accessToken = longLivedToken.getAccessToken();

        InstagramProfileResponse profile =
                instagramGraphClient.getProfile(accessToken);

        SocialAccount account = socialAccountRepository
                .findByUserIdAndPlatform(userId, Platform.INSTAGRAM)
                .orElseGet(SocialAccount::new);

        account.setUserId(userId);
        account.setPlatform(Platform.INSTAGRAM);
        account.setUserAccountId(profile.getId());
        account.setUserName(profile.getUserName());
        account.setAccessToken(accessToken);
        account.setTokenExpiry(tokenExpiry);
        account.setConnected(true);

        socialAccountRepository.save(account);
    }
    public void refreshToken(String userId) {
        SocialAccount account = getConnectedInstagramAccount(userId);
        LocalDateTime currentExpiry = account.getTokenExpiry();

        if (currentExpiry == null || !currentExpiry.isAfter(LocalDateTime.now())) {
            throw new IllegalStateException(
                    "Reconnect Instagram to obtain a valid long-lived token"
            );
        }

        LongLivedTokenResponse refreshedToken =
                instagramGraphClient.refreshAccessToken(account.getAccessToken());

        LocalDateTime newExpiry = calculateTokenExpiry(refreshedToken);

        account.setAccessToken(refreshedToken.getAccessToken());
        account.setTokenExpiry(newExpiry);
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
    private LocalDateTime calculateTokenExpiry(LongLivedTokenResponse response) {
        if (response == null
                || response.getAccessToken() == null
                || response.getAccessToken().isBlank()
                || response.getExpiresIn() == null
                || response.getExpiresIn() <= 0) {
            throw new IllegalStateException(
                    "Instagram did not return a valid long-lived token and expiry"
            );
        }

        return LocalDateTime.now().plusSeconds(response.getExpiresIn());
    }

}