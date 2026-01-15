package com.queezy.service;

import com.queezy.data.QuizRepository;
import com.queezy.model.Question;
import com.queezy.model.QuizAttempt;
import com.queezy.model.QuizResult;
import com.queezy.model.QuizStats;

import java.util.Collections;
import java.util.List;

/**
 * Application logic for running a quiz.
 *
 * This layer is independent from the UI so the same logic can be reused
 * if you later plug in a MySQL-backed repository or a different frontend.
 */
public class QuizService {

    private final QuizRepository repository;
    private final QuizStats stats;

    private List<Question> currentQuestions = Collections.emptyList();
    private int currentIndex = 0;
    private int correctCount = 0;
    private String currentQuizTitle = "Java Basics";

    public QuizService(QuizRepository repository, QuizStats stats) {
        this.repository = repository;
        this.stats = stats;
    }

    public void startNewQuiz(String quizId, String quizTitle) {
        this.currentQuestions = repository.loadQuestions(quizId);
        this.currentIndex = 0;
        this.correctCount = 0;
        this.currentQuizTitle = quizTitle;
    }

    public Question getCurrentQuestion() {
        if (currentIndex < 0 || currentIndex >= currentQuestions.size()) {
            return null;
        }
        return currentQuestions.get(currentIndex);
    }

    public int getCurrentQuestionNumber() {
        return currentIndex + 1;
    }

    public int getTotalQuestions() {
        return currentQuestions.size();
    }

    public boolean hasNextQuestion() {
        return currentIndex < currentQuestions.size() - 1;
    }

    /**
     * Submit an answer for the current question.
     *
     * @param selectedIndex index of the selected option (0-based)
     * @return true if the answer is correct, false otherwise
     */
    public boolean submitAnswer(int selectedIndex) {
        Question q = getCurrentQuestion();
        if (q == null) return false;
        boolean correct = selectedIndex == q.getCorrectIndex();
        if (correct) {
            correctCount++;
        }
        if (hasNextQuestion()) {
            currentIndex++;
        }
        return correct;
    }

    /**
     * Finish the quiz and record the attempt in stats.
     *
     * @return a QuizResult summary of this attempt
     */
    public QuizResult finishQuiz() {
        QuizResult result = new QuizResult(
                currentQuizTitle,
                getTotalQuestions(),
                correctCount
        );
        stats.addAttempt(new QuizAttempt(
                result.getQuizTitle(),
                result.getTotalQuestions(),
                result.getCorrectAnswers()
        ));
        return result;
    }

    public QuizStats getStats() {
        return stats;
    }

    public String getCurrentQuizTitle() {
        return currentQuizTitle;
    }
}


