package com.mycompany.quizgame;

import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String playAgain;

        /*
         Title: Do-While Loop Example
         Author: OpenAI/ChatGPT
         Date: 27/08/2025
         Code Version: (no code version)
         Availablity: https://chatgpt.com/share/68aecfd1-4cf4-8011-9877-914947d63ea3
         */
        do {

            // Below we have created some questions that are part of an array and is asked 
            /*
        Title: Abstract Class in Java
        Author: OpenAI/ChatGPT
        Date: 25/08/2025
        Code Version: (no code version)
        Availablity: https://chatgpt.com/share/68aecf27-6468-8011-8acc-bc567e581856
             */
            Question[] questions = {
                new MultipleChoice(
                "What is the capital of South Africa?", new String[]{"Pretoria", "Johannesburg", "Durban", "Limpopo"}, "Pretoria"),
                new TrueOrFalse(
                "Java is case sensitive.", "True"),
                new MultipleChoice(
                "Who is the president of South Africa currently?", new String[]{"Nelson Mandela", "FW De Klerk", "Jacob Zuma", "Cyril Ramaphosa"}, "Cyril Ramaphosa"),
                new TrueOrFalse(
                "The number 10 is odd.", "False"),
                new MultipleChoice(
                "Which shape has 3 sides?", new String[]{"Rectangle", "Square", "Triangle", "Circle"}, "Triangle"),
                new TrueOrFalse(
                "A square has 4 sides that are equal.", "True"),};

            // Now we will keep track of the player's score 
            int score = 0;

            System.out.println();
            System.out.println("--- Welcome to Teegan's Quiz Game! ---");
            System.out.println();
            System.out.println("Instructions: \n 1) You must answer in FULL. \n 2) Any wrong spelling results in an incorrect answer. \n 3) You may answer in any case you prefer.");
            System.out.println();

            // Below we will use a for-loop so we can display the questions and the options provided
            for (int i = 0; i < questions.length; i++) {
                System.out.println("Question " + (i + 1) + ":");     // prints the number for each question
                questions[i].askQuestion();
                System.out.print("\n Your answer: ");                  // prints your answer section
                String userAnswer = scanner.nextLine();
                System.out.println();

                if (questions[i].checkAnswer(userAnswer)) {          // <----- An if statement that checks the users answer and prints the result immediately 
                    System.out.println(" Your answer is correct ! \n");
                    score++;
                } else {
                    System.out.println(" Your answer is wrong ! ");
                    System.out.println(" The correct answer was:  " + questions[i].getCorrectAnswer() + "\n");    // <--- uses the getter method and questions array to gather the final total
                }
            }
            System.out.println("------------------------");
            System.out.println("--- Quiz Game Over ! ---");
            System.out.println(" Your score was : " + score + " out of " + questions.length);
            System.out.println("------------------------");
            System.out.println();

            if (score <= 2) {              // <--- Here I implemented a general comments section like feedback for the player using if statements 
                System.out.println(" General comment : " + " You did not do to well, better luck next time. ");
            } else if (score == 3 || score == 4) {
                System.out.println(" General comment: " + " You did decent! Keep going !! ");
            } else if (score >= 5) {
                System.out.println(" General comment: " + "You did amazing! ");

            }
            // Here we will ask the user if they want to play the quiz game again
            System.out.println();
            System.out.println("Do you want to play again? (yes/no):  ");
            playAgain = scanner.nextLine();

        } while (playAgain.equalsIgnoreCase("yes"));

        scanner.close();
        System.out.println();   // <---- spaced out the texts
        System.out.println("----- Thank you for playing Teegan's quiz game !!! -----"); // <-- Ended the quiz game 
        System.out.println();
    }

}
