package com.addressbook.exception;

public class DuplicateContactException extends RuntimeException {
    public DuplicateContactException(String msg) {
        super(msg);
    }
}