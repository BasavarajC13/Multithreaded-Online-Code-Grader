package com.grader.exceptions;

public class TimeLimitExceededException extends Exception {
    public TimeLimitExceededException(String message) {
        super(message);
    }
}