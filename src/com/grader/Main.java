package com.grader;

import com.grader.engine.Leaderboard;
import com.grader.engine.SandboxWorker;
import com.grader.exceptions.TimeLimitExceededException;
import com.grader.model.ContestSubmission;

public class Main {
    public static void main(String[] args) {
        int[] expected = {10, 20, 30};
        Leaderboard leaderboard = new Leaderboard();

        ContestSubmission[] submissions = {
            new ContestSubmission("Basavaraj", "P101", expected, new int[]{10, 20, 30}, 300, true),
            new ContestSubmission("Jeevan K M", "P101", expected, new int[]{10, 25, 30}, 200, false),
            new ContestSubmission("Darshan", "P101", expected, new int[]{10, 20, 30}, 5000, false),
            new ContestSubmission("K Mohammad Saad", "P101", expected, new int[]{10, 20, 30}, 400, false)
        };

        System.out.println("=== STARTING PARALLEL CODE EVALUATION (" + submissions[0].getGradingPolicy() + ") ===\n");

        SandboxWorker[] workers = new SandboxWorker[submissions.length];
        for (int i = 0; i < submissions.length; i++) {
            workers[i] = new SandboxWorker(submissions[i], leaderboard);
            workers[i].start();
        }

        for (int i = 0; i < workers.length; i++) {
            try {
                workers[i].join(2000);
                if (workers[i].isAlive()) {
                    workers[i].interrupt();
                    throw new TimeLimitExceededException("Submission #" + (i + 1) + " exceeded 2000ms limit.");
                }
            } catch (TimeLimitExceededException e) {
                System.out.println("[WATCHDOG ALERT] " + e.getMessage());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        for (SandboxWorker worker : workers) {
            try {
                worker.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        leaderboard.displayBoard();
    }
}