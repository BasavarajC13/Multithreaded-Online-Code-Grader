package com.grader.model;

import com.grader.exceptions.WrongAnswerException;

public interface Gradable {
    int evaluate() throws WrongAnswerException, InterruptedException;

    default String getGradingPolicy() {
        return "Strict 2000ms Sandbox Execution Policy";
    }
}