package com.queezy.data;

import com.queezy.model.Question;

import java.util.List;

/**
 * Data access boundary for quiz questions.
 *
 * For now this is implemented with in-memory dummy data.
 * Later, you can add a MySQL-backed implementation (e.g. MySqlQuizRepository)
 * that loads questions from the database without changing any UI code.
 */
public interface QuizRepository {

    /**
     * Load the questions for a given quiz identifier.
     *
     * @param quizId logical quiz identifier (e.g. "java_basics")
     * @return list of questions in the order they should be asked
     */
    List<Question> loadQuestions(String quizId);
}


