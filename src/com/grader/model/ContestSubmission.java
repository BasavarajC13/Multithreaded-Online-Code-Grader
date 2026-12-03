package com.grader.model;

import com.grader.exceptions.WrongAnswerException;

public class ContestSubmission extends CodeSubmission {
    private boolean isPriorityUser;

    public ContestSubmission(String studentName, String problemId, int[] expectedOutputs, int[] actualOutputs, long simulatedRuntimeMs, boolean isPriorityUser) {
        super(studentName, problemId, expectedOutputs, actualOutputs, simulatedRuntimeMs);
        this.isPriorityUser = isPriorityUser;
    }

    public boolean isPriorityUser() {
        return isPriorityUser;
    }

    // Overloaded method: deducts late/penalty points while keeping max score at 100
    public int evaluate(int penaltyPoints) throws WrongAnswerException, InterruptedException {
        int baseScore = super.evaluate();
        return Math.max(0, baseScore - penaltyPoints);
    }
}