package com.devsu.hackerearth.backend.client.exception;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(Long id) {
        super("client not found with id " + id);
    }
}
