/**
 * The start of the game driver file.
 */

import java.util.*;

public class game{
    public static void main(String[] args) {

        //Create scanner for input
        Scanner input = new Scanner(System.in);

        //categories stuff example - Brooks
        ArrayList <Category> Categories = new ArrayList<>(); //List for all categories in game
        Category popculture = new Category("Pop Culture", new ArrayList<>()); //example of creating a category (empty list)
        Categories.add(popculture); //adding to the list of categories

        //Category 1 Questions - looks great! - Brooks
        Question c1q1 = new Question (100, "C1Q1", "C1A1");
        Question c1q2 = new Question (200, "C1Q2", "C1A2");
        Question c1q3 = new Question (300, "C1Q3", "C1A3");
        Question c1q4 = new Question (400, "C1Q4", "C1A4");
        Question c1q5 = new Question (500, "C1Q5", "C1A5");
        Category oC1 = new Category("Category-1", Arrays.asList(c1q1, c1q2, c1q3, c1q4, c1q5)); //Category 1 list
        //Category 2 Questions
        Question c2q1 = new Question (100, "C2Q1", "C2A1");
        Question c2q2 = new Question (200, "C2Q2", "C2A2");
        Question c2q3 = new Question (300, "C2Q3", "C2A3");
        Question c2q4 = new Question (400, "C2Q4", "C2A4");
        Question c2q5 = new Question (500, "C2Q5", "C2A5");
        Category oC2 = new Category("Category-2", Arrays.asList(c2q1, c2q2, c2q3, c2q4, c2q5)); //Category 2 list


        
        Categories.add(oC1);
        Categories.add(oC2);



        /// Ask for player count (this will be surprisingly annoying to implement, I think)
        //int playercount = input.nextInt();

        //Manually make player 1 because above isnt implemented
        Player Player1 = new Player(1,0);

        System.out.println("Trivia game time!");

        int can = 0; // can for "can continue playing"
        // Loop while categories still exist (we could remove categories from the Categories list once there are no questions
        while (can != Categories.size())
        {
            //Draw board
            for (int i = 0; i < Categories.size(); i++)
            {
                System.out.print(Categories.get(i).getName() + ":");
                for (int l = 1; l <= Categories.get(i).getList().size(); l++)
                {
                    System.out.printf("%5d", oC1.getQ(l).getValue());
                }
                System.out.println("\n");
            }
            ///

            //Display player 1's points if they have any
            if (Player1.getPoints() != 0){System.out.printf("Player %d has %d points%n",Player1.getName(),Player1.getPoints());}

            System.out.println("Pick a category and value (No spacing, separate by a colon. ex: \"Presidents:100\")");
            String userinp = input.nextLine();

            String[] selected = userinp.split(":", 2); //Split input
            String chosenCat = selected[0]; //0th index of input is category name
            int chosenValue = Integer.parseInt(selected[1]); //1st index is value, turn into int
            int chosenValueIndex = chosenValue/100; // Divide by 100 to get index since value is a multiple of 100


            int chosenCatIndex = -1; // variable for loop below
            //Because Java can't make dynamic variables, manually find the question
            for (int i = 0; i < Categories.size(); i++)
            {
                if (Categories.get(i).getName().equalsIgnoreCase(chosenCat)) //Get Category's index, get category's name
                {
                    chosenCatIndex = i; // Save index in Categories of the chosen category
                    break;
                }
            }




            Question askingQuestion = Categories.get(chosenCatIndex).getQ(chosenValueIndex); // Get the question to ask
            System.out.printf("%s%s%n%s", "Question: ", askingQuestion.getQuestion(), "What is your answer? "); // Ask it
            String givenAnswer = input.nextLine(); // Get their answer

            if (givenAnswer.toLowerCase().equals(askingQuestion.getAnswer().toLowerCase())) // Ignore case
            {
                System.out.println("That was Correct!");
                Player1.addPoints(chosenValue); // Add their points
            } else
            {
                System.out.printf("%s%n%s%s","Sorry, that was incorrect.","Correct answer was ", askingQuestion.getAnswer()); // Tell correct answer
            }

            /// You would remove the question here, but that method doesnt work yet


            System.out.println("Press any button to continue");
            input.nextLine(); //Blank to let them see results before moving on (because of all the lines that get created

            System.out.println("\n\n\n\nNext question!\n");

        }

    }
}