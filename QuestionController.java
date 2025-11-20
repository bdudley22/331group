

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

public class QuestionController {

    private Game game; //reference to the game driver, that will hold questions, player stats etc.. whatever we want it to.

    public void setGame(Game game) {
        this.game = game;
    }
    @FXML
    private Label QuestionLabel;

    @FXML
    private TextField AnswerTextField;

    @FXML
    private void SubmitButton(ActionEvent event) {
        // (Optional) Check if the answer is correct – if needed

        // Disable and darken the previously clicked button
        game.disableLastClickedButton();

        // Go to the "Correct" screen (you can also conditionally use correct/wrong screens)
        game.showCorrectScene();
    }


    public void initialize() {
        // Code to run when the FXML is loaded
        String question1 = "What is the name of the town you were born in? I am testing the length of this.";
        QuestionLabel.setText(question1); //sets the text to show in the box above the submit bar. -Brooks

    }


    //new method, when player clicks submit in the question scene, it launches the correct answer scene. - Brooks
    public void CorrectAnswer(){
        game.disableLastClickedButton();  // disable the used button
        game.showCorrectScene();          // show correct screen
    }
}