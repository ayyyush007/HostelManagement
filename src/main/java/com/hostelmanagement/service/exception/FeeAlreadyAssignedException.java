package com.hostelmanagement.service.exception;

public class FeeAlreadyAssignedException extends RuntimeException {

    public FeeAlreadyAssignedException(String message) {
        super(message);
    }
}