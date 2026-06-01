package com.PostStream.posts.exception;

public class PostNotFoundException extends RuntimeException{

    public PostNotFoundException(){
        super("Post Not Found");
    }
}
