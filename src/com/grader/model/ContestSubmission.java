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

    public int evaluate(int bonusPoints) throws WrongAnswerException, InterruptedException {
        return super.evaluate() + bonusPoints;
    }
}