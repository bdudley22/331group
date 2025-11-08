/**
 * The start of the game driver file.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class game{
    public static void main(String[] args) {
        System.out.println("Hello World :)");
        //creating the category objects here. (these are not gonna work properly until category class constructor is done)
        Category se = new Category("Software Engineering");
        Category cs = new Category("Computer-Science"); 

        //now start with the questions.
        Question one = new Question (200, "Group 1", "Who is the best 331 group");
        //etc..
        //addquestion is a method in category, and it just appends the question to the category via a list.
        cs.addQuestion(one);

        
        //and then once we have all that stuff done, I think just start the game loop here maybe.
        System.out.println("Trivia game time.");
        //what category?
        //what value?
        //retrieve the specific question object that has the specified value from the player, from its category.
        //displays question
        //validates user input for wrong/right answer etc.
        //repeats until player either reaches certain score or quits

    }
}