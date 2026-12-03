package com.grader.model;

public abstract class Submission implements Gradable {
    protected String studentName;
    protected String problemId;
    public static final int MAX_SCORE = 100;

    public Submission(String studentName, String problemId) {
        this.studentName = studentName;
        this.problemId = problemId;
    }

    public String getStudentName() {
        return studentName;
    }
}