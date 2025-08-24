package com.devsu.hackerearth.backend.account.exception;

public class DuplicateAccountException extends RuntimeException {
    public DuplicateAccountException(String number) {
        super("Account number is already exists: " + number);
    }
}
