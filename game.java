/**
 * The start of the game driver file.
 */

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.*;
import javafx.scene.control.Button;

public class Game extends Application{ //idrk what application does but I just copied it from the lab7 setup.
    //begin basic class parameters list.
    private Stage primaryStage;
    private Scene boardscene;  //main board scene
    private Scene Qscene; //question scene
    private Button lastSelectedButton;
    private Button lastClickedButton;
    private Scene correctScene; //correct answer scene
    private ArrayList<Category> Categories;

    public void showQuestionScene() {
        primaryStage.setScene(Qscene);
    }//showQ scene method. acts like a lightswitch, switches scenes everytime its called. -  Brooks
    public void showJeopardyBoard() {
        primaryStage.setScene(boardscene);
    }//smae thing but for the regular board
    public void showCorrectScene() {
        primaryStage.setScene(correctScene);
    }//smae thing but for the correct screen
    public void setLastSelectedButton(Button button) {
        this.lastSelectedButton = button;
    }
    public void setLastClickedButton(Button button) {
        this.lastClickedButton = button;
    }
    public void disableLastClickedButton() {
        if (lastClickedButton != null) {
            lastClickedButton.setDisable(true);
            lastClickedButton.setStyle("-fx-background-color: #333333; -fx-text-fill: grey;");
        }
    }
    public static void main(String[] args) {
        launch(args); //I think this comes from the application extension? copied from lab7.
    }//main

    @Override
    public void start(Stage primaryStage) throws IOException { //again copied from lab7s setup, this is where all the logic happens basically.
        Categories = new ArrayList<>(); //List for all categories in game
        Category popculture = new Category("Pop Culture", new ArrayList<>()); //example of creating a category (empty list)
        Categories.add(popculture); //adding to the list of categories
        this.primaryStage = primaryStage; //saving the stage so it can be accessed elsewhere.
        //history Questions - looks great! - Brooks
        Question c1q1 = new Question (100, "C1Q1", "C1A1");
        Question c1q2 = new Question (200, "C1Q2", "C1A2");
        Question c1q3 = new Question (300, "C1Q3", "C1A3");
        Question c1q4 = new Question (400, "C1Q4", "C1A4");
        Question c1q5 = new Question (500, "C1Q5", "C1A5");
        Category history = new Category("History", Arrays.asList(c1q1, c1q2, c1q3, c1q4, c1q5)); //History list

        //pop culture Questions
        Question c2q1 = new Question (100, "C2Q1", "C2A1");
        Question c2q2 = new Question (200, "C2Q2", "C2A2");
        Question c2q3 = new Question (300, "C2Q3", "C2A3");
        Question c2q4 = new Question (400, "C2Q4", "C2A4");
        Question c2q5 = new Question (500, "C2Q5", "C2A5");
        Category popCulture = new Category("Pop Culture", Arrays.asList(c2q1, c2q2, c2q3, c2q4, c2q5));//Pop Culture list

        //current events Questions
        Question c3q1 = new Question (100, "C3Q1", "C3A1");
        Question c3q2 = new Question (200, "C3Q2", "C3A2");
        Question c3q3 = new Question (300, "C3Q3", "C3A3");
        Question c3q4 = new Question (400, "C3Q4", "C3A4");
        Question c3q5 = new Question (500, "C3Q5", "C3A5");
        Category currentEvents = new Category("Current Events", Arrays.asList(c3q1, c3q2, c3q3, c3q4, c3q5));//currentEvents list

        //Geography questions
        Question c4q1 = new Question (100, "C4Q1", "C4A1");
        Question c4q2 = new Question (200, "C4Q2", "C4A2");
        Question c4q3 = new Question (300, "C4Q3", "C4A3");
        Question c4q4 = new Question (400, "C4Q4", "C4A4");
        Question c4q5 = new Question (500, "C4Q5", "C4A5");
        Category geography = new Category("Geography", Arrays.asList(c4q1, c4q2, c4q3, c4q4, c4q5));//Geography list

        //Sports questions
        Question c5q1 = new Question (100, "C5Q1", "C5A1");
        Question c5q2 = new Question (200, "C5Q2", "C5A2");
        Question c5q3 = new Question (300, "C5Q3", "C5A3");
        Question c5q4 = new Question (400, "C5Q4", "C5A4");
        Question c5q5 = new Question (500, "C5Q5", "C5A5");
        Category sports = new Category("Sports", Arrays.asList(c5q1, c5q2, c5q3, c5q4, c5q5));//Sports list

        //Animals questions
        Question c6q1 = new Question (100, "C6Q1", "C6A1");
        Question c6q2 = new Question (200, "C6Q2", "C6A2");
        Question c6q3 = new Question (300, "C6Q3", "C6A3");
        Question c6q4 = new Question (400, "C6Q4", "C6A4");
        Question c6q5 = new Question (500, "C6Q5", "C6A5");
        Category animals = new Category("Animals", Arrays.asList(c6q1, c6q2, c6q3, c6q4, c6q5));//animals list

        //Science questions
        Question c7q1 = new Question (100, "C7Q1", "C7A1");
        Question c7q2 = new Question (200, "C7Q2", "C7A2");
        Question c7q3 = new Question (300, "C7Q3", "C7A3");
        Question c7q4 = new Question (400, "C7Q4", "C7A4");
        Question c7q5 = new Question (500, "C7Q5", "C7A5");
        Category science = new Category("Science", Arrays.asList(c7q1, c7q2, c7q3, c7q4, c7q5));//Science list

        //Math questions
        Question c8q1 = new Question (100, "C8Q1", "C8A1");
        Question c8q2 = new Question (200, "C8Q2", "C8A2");
        Question c8q3 = new Question (300, "C8Q3", "C8A3");
        Question c8q4 = new Question (400, "C8Q4", "C8A4");
        Question c8q5 = new Question (500, "C8Q5", "C8A5");
        Category math = new Category("Math", Arrays.asList(c8q1, c8q2, c8q3, c8q4, c8q5));//math list

        //Food and Drink questions
        Question c9q1 = new Question (100, "C9Q1", "C9A1");
        Question c9q2 = new Question (200, "C9Q2", "C9A2");
        Question c9q3 = new Question (300, "C9Q3", "C9A3");
        Question c9q4 = new Question (400, "C9Q4", "C9A4");
        Question c9q5 = new Question (500, "C9Q5", "C9A5");
        Category foodDrink = new Category("Food and Drink", Arrays.asList(c9q1, c9q2, c9q3, c9q4, c9q5));//food and drink list

        //General Knowledge questions
        Question c10q1 = new Question (100, "C10Q1", "C10A1");
        Question c10q2 = new Question (200, "C10Q2", "C10A2");
        Question c10q3 = new Question (300, "C10Q3", "C10A3");
        Question c10q4 = new Question (400, "C10Q4", "C10A4");
        Question c10q5 = new Question (500, "C10Q5", "C10A5");
        Category generalKnowledge = new Category("General Knowledge", Arrays.asList(c10q1, c10q2, c10q3, c10q4, c10q5));//general knowledge list


        Categories.add(history);
        Categories.add(popCulture);
        Categories.add(currentEvents);
        Categories.add(geography);
        Categories.add(sports);
        Categories.add(animals);
        Categories.add(science);
        Categories.add(math);
        Categories.add(foodDrink);
        Categories.add(generalKnowledge);
        //10 categories for game use - Ian

        //##################################################################
        //began integrating javafx instead of terminal logic below - Brooks
        //##################################################################

        FXMLLoader loader = new FXMLLoader(getClass().getResource("Jepardy Board.fxml")); //loading the fxml file, copied from lab7. (main board)
        FXMLLoader loaderQ = new FXMLLoader(getClass().getResource("QuestionScene.fxml")); //loading the question scene by Melana. - Brooks
        FXMLLoader loaderC = new FXMLLoader(
                getClass().getResource("CorrectScreen.fxml")
        ); //loading correct question scene.
        Parent root = loader.load(); //mainboard scene
        Parent Qroot = loaderQ.load(); //question scene
        Parent Croot = loaderC.load(); //correct question scene
        QuestionController questionController = loaderQ.getController(); //retrieving the controller I linked to the fxml.
        questionController.setGame(this); //this is how controller and game will talk to eachother. (this) is the current instance of the game.
        JeopardyBoardController controller = loader.getController(); //retrieving the controller I linked to the fxml.
        controller.setGame(this); //^
        CorrectScreenController correctScreenController = loaderC.getController();
        correctScreenController.setGame(this);
        this.boardscene = new Scene(root); //storing scenes into class game
        this.Qscene = new Scene(Qroot);
        this.correctScene = new Scene(Croot);
        primaryStage.setTitle("Jeopardy Game Group 1 project yippee");
        primaryStage.setScene(boardscene);
        primaryStage.show();


    }//start
}//class












        //##################################################################
        //commented out previous terminal logic - Brooks.
        //##################################################################


        /// Ask for player count (this will be surprisingly annoying to implement, I think)
        //int playercount = input.nextInt(); - w javafx/scenebuilder we wont be using input anymore. - Brooks

        //Manually make player 1 because above isnt implemented
        //Player Player1 = new Player(1,0);

        //int can = 0; // can for "can continue playing"
        // Loop while categories still exist (we could remove categories from the Categories list once there are no questions
        // while (can != Categories.size())
        // {
        //     //Draw board
        //     for (int i = 0; i < Categories.size(); i++)
        //     {
        //         System.out.print(Categories.get(i).getName() + ":");
        //         for (int l = 1; l <= Categories.get(i).getList().size(); l++)
        //         {
        //             System.out.printf("%5d", oC1.getQ(l).getValue());
        //         }
        //         System.out.println("\n");
        //     }
            ///

            //Display player 1's points if they have any
            //if (Player1.getPoints() != 0){System.out.printf("Player %d has %d points%n",Player1.getName(),Player1.getPoints());}

            // System.out.println("Pick a category and value (No spacing, separate by a colon. ex: \"Presidents:100\")");
            // String userinp = input.nextLine();

            // String[] selected = userinp.split(":", 2); //Split input
            // String chosenCat = selected[0]; //0th index of input is category name
            // int chosenValue = Integer.parseInt(selected[1]); //1st index is value, turn into int
            // int chosenValueIndex = chosenValue/100; // Divide by 100 to get index since value is a multiple of 100


            // int chosenCatIndex = -1; // variable for loop below
            // //Because Java can't make dynamic variables, manually find the question
            // for (int i = 0; i < Categories.size(); i++)
            // {
            //     if (Categories.get(i).getName().equalsIgnoreCase(chosenCat)) //Get Category's index, get category's name
            //     {
            //         chosenCatIndex = i; // Save index in Categories of the chosen category
            //         break;
            //     }
            // }




            // Question askingQuestion = Categories.get(chosenCatIndex).getQ(chosenValueIndex); // Get the question to ask
            // System.out.printf("%s%s%n%s", "Question: ", askingQuestion.getQuestion(), "What is your answer? "); // Ask it
            // String givenAnswer = input.nextLine(); // Get their answer

            // if (givenAnswer.toLowerCase().equals(askingQuestion.getAnswer().toLowerCase())) // Ignore case
            // {
            //     System.out.println("That was Correct!");
            //     Player1.addPoints(chosenValue); // Add their points
            // } else
            // {
            //     System.out.printf("%s%n%s%s","Sorry, that was incorrect.","Correct answer was ", askingQuestion.getAnswer()); // Tell correct answer
            // }

            // /// You would remove the question here, but that method doesnt work yet


            // System.out.println("Press any button to continue");
            // input.nextLine(); //Blank to let them see results before moving on (because of all the lines that get created

            // System.out.println("\n\n\n\nNext question!\n");



