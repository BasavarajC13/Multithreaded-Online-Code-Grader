package com.grader.model;

import com.grader.exceptions.WrongAnswerException;

public class CodeSubmission extends Submission {
    protected int[] expectedOutputs;
    protected int[] actualOutputs;
    protected long simulatedRuntimeMs;

    public CodeSubmission(String studentName, String problemId, int[] expectedOutputs, int[] actualOutputs, long simulatedRuntimeMs) {
        super(studentName, problemId);
        this.expectedOutputs = expectedOutputs;
        this.actualOutputs = actualOutputs;
        this.simulatedRuntimeMs = simulatedRuntimeMs;
    }

    @Override
    public int evaluate() throws WrongAnswerException, InterruptedException {
        Thread.sleep(simulatedRuntimeMs);
        for (int i = 0; i < expectedOutputs.length; i++) {
            if (actualOutputs[i] != expectedOutputs[i]) {
                throw new WrongAnswerException("Test Case " + (i + 1) + " Failed: Expected " + expectedOutputs[i] + ", Got " + actualOutputs[i]);
            }
        }
        return MAX_SCORE;
    }
}