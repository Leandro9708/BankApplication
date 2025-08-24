package com.devsu.hackerearth.backend.account.exception;

public class AccountNotActiveException extends RuntimeException{
    public AccountNotActiveException(Long id) {
        super("Account not active with id " + id);
    }
}
