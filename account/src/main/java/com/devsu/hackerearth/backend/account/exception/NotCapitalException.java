package com.devsu.hackerearth.backend.account.exception;

public class NotCapitalException extends RuntimeException {
    public NotCapitalException() {
        super("Insuficient capital");
    }
}
