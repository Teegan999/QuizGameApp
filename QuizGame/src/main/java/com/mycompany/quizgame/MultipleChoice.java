package com.mycompany.quizgame;

public class MultipleChoice extends Question {

    // A private field for the game options, as an array
    private String[] options;

    public MultipleChoice(String questionText, String[] options, String correctAnswer) {
        super(questionText, correctAnswer);  // call parent constructor from the base class 
        this.options = options;
    }

    public String[] getOptions() {    // <--- implement a getter to give the user an option to pick
        return options;
    }

    @Override
    public void askQuestion() {
        System.out.println(getQuestionText());
        for (int i = 0; i < options.length; i++) {    // <--- Use for loop to go through the number of options according to array elements

            char letter = (char) ('A' + i);
            System.out.println(letter + ") " + options[i]);
        }

    }
}
