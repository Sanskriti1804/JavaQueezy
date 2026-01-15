package com.queezy.data;

import com.queezy.model.Question;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory dummy implementation of QuizRepository.
 *
 * Replace this with a MySQL-backed implementation later by:
 *  - Creating a class like MySqlQuizRepository that implements QuizRepository
 *  - Wiring it into QuizService instead of this dummy class
 */
public class DummyQuizRepository implements QuizRepository {

    @Override
    public List<Question> loadQuestions(String quizId) {
        // Ignore quizId for now; return a fixed set of 10 questions
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                1,
                "What is the size of int in Java?",
                new String[]{"8 bits", "16 bits", "32 bits", "64 bits"},
                2
        ));

        questions.add(new Question(
                2,
                "Which keyword is used to inherit a class in Java?",
                new String[]{"implement", "extends", "inherits", "super"},
                1
        ));

        questions.add(new Question(
                3,
                "Which collection does not allow duplicate elements?",
                new String[]{"List", "Set", "Map", "Queue"},
                1
        ));

        questions.add(new Question(
                4,
                "Which method is the entry point of a Java application?",
                new String[]{"start()", "run()", "main()", "init()"},
                2
        ));

        questions.add(new Question(
                5,
                "Which of these is not a Java primitive type?",
                new String[]{"int", "char", "String", "boolean"},
                2
        ));

        questions.add(new Question(
                6,
                "Which keyword is used to create an object?",
                new String[]{"new", "this", "super", "create"},
                0
        ));

        questions.add(new Question(
                7,
                "Which package contains the Collections Framework?",
                new String[]{"java.util", "java.lang", "java.io", "java.net"},
                0
        ));

        questions.add(new Question(
                8,
                "Which statement is true about interfaces in Java?",
                new String[]{
                        "They can have instance fields",
                        "They support multiple inheritance of type",
                        "They cannot be implemented by classes",
                        "They must contain only default methods"
                },
                1
        ));

        questions.add(new Question(
                9,
                "Which exception is thrown when dividing by zero (int)?",
                new String[]{
                        "NullPointerException",
                        "IllegalArgumentException",
                        "ArithmeticException",
                        "IndexOutOfBoundsException"
                },
                2
        ));

        questions.add(new Question(
                10,
                "Which keyword prevents a class from being subclassed?",
                new String[]{"final", "static", "const", "private"},
                0
        ));

        return questions;
    }
}


