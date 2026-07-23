package com.PostStream.auth.repository;

import com.PostStream.auth.model.SocialAccount;
import com.PostStream.posts.dto.Platform;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface SocialAccountRepository extends MongoRepository<SocialAccount,String> {

    Optional<SocialAccount> findByUserIdAndPlatform(String userId, Platform platform);
}
