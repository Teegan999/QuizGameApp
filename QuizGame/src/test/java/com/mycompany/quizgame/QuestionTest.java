package com.mycompany.quizgame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuestionTest {

    // The unit tests below ensures that my methods are working properly so as to avoid any discrepancies in my quiz app
    // I tested for both valid and invalid scenarios
    @Test
    public void testMultipleChoiceCorrectAnswer() {    // <--- Here I tested for a correct MCQ answer 
        Question question = new MultipleChoice("How many days in a year? ", new String[]{"200, 300, 356, 365 "}, "365");

        assertTrue(question.checkAnswer("365"), "Expected '365' to be correct");

    }

    @Test
    public void testIncorrectMultipleChoice() {    // <--- Here I tested for the incorrect MCQ answer
        Question question = new MultipleChoice("How many days in a year? ", new String[]{"200, 300, 356, 365 "}, "365");

        assertFalse(question.checkAnswer("200"), "Expected '200' to be incorrect");
    }

    @Test
    public void testTrueOrFalseCorrectAnswer() {   // <--- Here I tested for a valid T/F answer 
        Question question = new TrueOrFalse("Java is case sensitive.", "True");

        assertTrue(question.checkAnswer("True"), "Expected 'True' to be correct");
    }

    @Test
    public void testTrueOrFalseIncorrectAnswer() {   // <--- Here I tested for the invalid T/F answer
        Question question = new TrueOrFalse("Java is case sensitive.", "True");

        assertFalse(question.checkAnswer("False"), "Expected 'False' to be correct");

    }

    @Test
    public void testGetCorrectAnswer() {   // <--- I tested my getter method so that it does the correct thing 
        Question question = new MultipleChoice("What shape has 3 equal sides?", new String[]{"Triangle", "Circle", "Square", "Rectangle"}, "Triangle");

        assertEquals("Triangle", question.getCorrectAnswer(), "Correct answer should be 'Triangle'");
    }

}
