package com.grader.engine;

public class Leaderboard {
    private String[] names = new String[10];
    private int[] scores = new int[10];
    private int count = 0;

    public synchronized void recordResult(String studentName, int score) {
        names[count] = studentName;
        scores[count] = score;
        count++;
    }

    public void displayBoard() {
        System.out.println("\n================ LIVE CONTEST LEADERBOARD ================");
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (scores[j] < scores[j + 1]) {
                    int tempScore = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = tempScore;

                    String tempName = names[j];
                    names[j] = names[j + 1];
                    names[j + 1] = tempName;
                }
            }
        }
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + names[i] + "  -->  " + scores[i] + " pts");
        }
        System.out.println("==========================================================");
    }
}