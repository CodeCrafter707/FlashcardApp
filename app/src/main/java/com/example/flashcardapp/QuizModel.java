package com.example.flashcardapp;

public class QuizModel {

    String question;
    String option1, option2, option3, option4;
    String correctAnswer;

    public QuizModel(String question,
                     String option1,
                     String option2,
                     String option3,
                     String option4,
                     String correctAnswer) {

        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.correctAnswer = correctAnswer;
    }
}