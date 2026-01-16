package com.queezy.data;

import com.queezy.model.Question;

import java.util.List;

public interface QuizRepository {

    List<Question> loadQuestions(String quizId);
}


