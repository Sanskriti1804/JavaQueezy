package com.queezy.model;

public class QuizAttempt {
    private final String title;
    private final int totalQuestions;
    private final int correctAnswers;

    public QuizAttempt(String title, int totalQuestions, int correctAnswers) {
        this.title = title;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
    }

    public String getTitle() {
        return title;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public boolean isPassed() {
        if (totalQuestions == 0) return false;
        double ratio = (double) correctAnswers / (double) totalQuestions;
        return ratio >= 0.6;
    }

    public int getScorePercent() {
        if (totalQuestions == 0) return 0;
        return (int) Math.round((correctAnswers * 100.0) / totalQuestions);
    }
}


