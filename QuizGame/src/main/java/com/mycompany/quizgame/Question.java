package com.mycompany.quizgame;

/*
Title: Abstract Class in Java
    Author: OpenAI/ChatGPT
    Date: 25/08/2025
    Code Version: (no code version)
    Availablity: https://chatgpt.com/share/68aecf27-6468-8011-8acc-bc567e581856
 */
public abstract class Question {

    private String questionText;      // <---- Information hiding has been implemented 
    private String correctAnswer;     //  <---- Private fields for variables

    // Constructor shown below:
    public Question(String questionText, String correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }

    // This is a getter method, which receives the question for the user to answer
    public String getQuestionText() {
        return questionText;
    }

    // We are getting the correct answer for the quiz questions so we can correct the user 
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    // This is a boolean method which checks the answer regardless of the case used
    public boolean checkAnswer(String answer) {
        return correctAnswer.equalsIgnoreCase(answer.trim());
    }

    // A method that will be used to base questions on this class
    public abstract void askQuestion();

}
