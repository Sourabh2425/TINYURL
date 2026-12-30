package com._rabh.url_shortener.exception;

public class AliasNotAvailableException extends RuntimeException{
    public AliasNotAvailableException(String message){
        super(message);
    }
}
