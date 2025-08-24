package com.devsu.hackerearth.backend.account.exception;

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(Long id) {
        super("account not found with id " + id);
    }
}
