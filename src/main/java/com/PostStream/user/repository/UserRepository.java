package com.PostStream.user.repository;

import com.PostStream.user.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User,String> {
    User findByUserName(String userName);

    void deleteByUsername(String userName);
}
