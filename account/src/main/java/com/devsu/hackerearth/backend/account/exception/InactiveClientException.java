package com.devsu.hackerearth.backend.account.exception;

public class InactiveClientException extends RuntimeException {
    public InactiveClientException(long id) {
        super("Inactive client with id " + id);
    }
}
