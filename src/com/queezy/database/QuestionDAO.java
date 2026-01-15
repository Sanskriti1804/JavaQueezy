package com.queezy.database;

import com.queezy.model.Question;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAO {

    public static List<Question> getAllQuestions() {

        List<Question> questions = new ArrayList<>();

        try (
                Connection con = database.DBConnection.getConnection();
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM questions")
        ) {

            while (rs.next()) {

                String[] options = {
                        rs.getString("option1"),
                        rs.getString("option2"),
                        rs.getString("option3"),
                        rs.getString("option4")
                };

                Question q = new Question(
                        rs.getInt("id"),
                        rs.getString("question"),
                        options,
                        rs.getInt("correct_option")
                );

                questions.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return questions;
    }
}

