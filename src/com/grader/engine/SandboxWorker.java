package com.grader.engine;

import com.grader.exceptions.WrongAnswerException;
import com.grader.model.ContestSubmission;

public class SandboxWorker extends Thread {
    private ContestSubmission submission;
    private Leaderboard leaderboard;

    public SandboxWorker(ContestSubmission submission, Leaderboard leaderboard) {
        this.submission = submission;
        this.leaderboard = leaderboard;
        if (submission.isPriorityUser()) {
            setPriority(Thread.MAX_PRIORITY);
        }
    }

    @Override
    public void run() {
        String name = submission.getStudentName();
        System.out.println("[RUNNING] Evaluating submission for: " + name);
        try {
            int score = submission.isPriorityUser() ? submission.evaluate(10) : submission.evaluate();
            leaderboard.recordResult(name, score);
            System.out.println("[ACCEPTED] " + name + " passed all test cases! Score: " + score);
        } catch (WrongAnswerException e) {
            leaderboard.recordResult(name, 0);
            System.out.println("[WRONG ANSWER] " + name + " -> " + e.getMessage());
        } catch (InterruptedException e) {
            leaderboard.recordResult(name, 0);
            System.out.println("[TIME LIMIT EXCEEDED] " + name + " -> Infinite loop detected! Thread terminated.");
        }
    }
}