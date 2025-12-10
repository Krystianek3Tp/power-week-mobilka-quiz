package com.example.quiz;

import java.lang.reflect.Constructor;

public class Question {
    int image;
    String question;
    String answerA;
    String answerB;
    String answerC;

    char correctAnswer;

    public Question(int image, String question, String answerA, String answerB, String answerC, char correctAnswer) {
        this.image = image;
        this.question = question;
        this.answerA = answerA;
        this.answerB = answerB;
        this.answerC = answerC;
        this.correctAnswer = correctAnswer;
    }
}
