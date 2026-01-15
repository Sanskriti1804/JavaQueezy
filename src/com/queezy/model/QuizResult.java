package com.queezy.model;

public class QuizResult {
    private final String quizTitle;
    private final int totalQuestions;
    private final int correctAnswers;

    public QuizResult(String quizTitle, int totalQuestions, int correctAnswers) {
        this.quizTitle = quizTitle;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
    }

    public String getQuizTitle() {
        return quizTitle;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getScorePercent() {
        if (totalQuestions == 0) return 0;
        return (int) Math.round(correctAnswers * 100.0 / totalQuestions);
    }

    public boolean isPassed(double passThresholdPercent) {
        return getScorePercent() >= passThresholdPercent;
    }
}


