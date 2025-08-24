package com.devsu.hackerearth.backend.account.exception;

public class GlobalCustomException extends RuntimeException{
    public GlobalCustomException(Exception exception) {
        super(exception);
    }
}
