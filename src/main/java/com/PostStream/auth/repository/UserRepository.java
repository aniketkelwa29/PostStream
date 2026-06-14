package com.PostStream.auth.repository;

import com.PostStream.auth.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User,String> {
    User findByUserName(String userName);

    void deleteByUserName(String userName);

    boolean existsByUserName(String userName);

    boolean existsByEmailId(String emailId);
}
