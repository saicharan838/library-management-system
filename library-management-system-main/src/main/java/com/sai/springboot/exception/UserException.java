package com.sai.springboot.exception;

public class UserException extends RuntimeException{

    public UserException(String name){
        super(name);
    }
}
