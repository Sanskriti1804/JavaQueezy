package com.queezy.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizStats {

    private final List<QuizAttempt> attempts = new ArrayList<>();

    public void addAttempt(QuizAttempt attempt) {
        attempts.add(attempt);
    }

    public List<QuizAttempt> getAttempts() {
        return Collections.unmodifiableList(attempts);
    }

    public int getTotalAttempts() {
        return attempts.size();
    }

    public int getAverageScore() {
        if (attempts.isEmpty()) return 0;
        int sum = 0;
        for (QuizAttempt a : attempts) {
            sum += a.getScorePercent();
        }
        return Math.round(sum / (float) attempts.size());
    }

    public int getPassCount() {
        int count = 0;
        for (QuizAttempt a : attempts) {
            if (a.isPassed()) count++;
        }
        return count;
    }

    public QuizAttempt getLatestAttempt() {
        if (attempts.isEmpty()) return null;
        return attempts.get(attempts.size() - 1);
    }
}

