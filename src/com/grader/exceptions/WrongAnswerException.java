package com.grader.exceptions;

public class WrongAnswerException extends Exception {
    public WrongAnswerException(String message) {
        super(message);
    }
}