package com.PostStream.posts.validator;

import com.PostStream.posts.dto.Postdto;
import com.PostStream.posts.exception.InvalidPostException;
import org.springframework.stereotype.Component;

@Component
public class PostValidator {

    private static final int MAX_TITLE = 50;
    private static final int MAX_CONTENT = 1000;

    public void checkPostValidity(Postdto dto){

        String title = dto.getTitle();
        String content = dto.getContent();

        if(title == null || title.trim().isEmpty()){

            throw new InvalidPostException(
                    "Title cannot be empty"
            );

        }

        if(title.length() > MAX_TITLE){

            throw new InvalidPostException(
                    "Title exceeds maximum length"
            );

        }

        if(content == null || content.trim().isEmpty()){

            throw new InvalidPostException(
                    "Content cannot be empty"
            );

        }

        if(content.length() > MAX_CONTENT){

            throw new InvalidPostException(
                    "Content exceeds maximum length"
            );

        }

    }

}