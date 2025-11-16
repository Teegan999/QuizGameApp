package com.mycompany.quizgame;

public class TrueOrFalse extends Question {

    public TrueOrFalse(String questionText, String correctAnswer) {
        super(questionText, correctAnswer);

    }

    // We call the abstract method to ask the true/false question
    @Override
    public void askQuestion() {
        System.out.println(getQuestionText() + " (True/False)");

    }
}
