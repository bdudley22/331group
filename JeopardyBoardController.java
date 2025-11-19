//Controller class for the main board. FXML -> controller -> main driver (game). 


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.io.IOException;

public class JeopardyBoardController {
    private Game game; //reference to the game driver, that will hold questions, player stats etc.. whatever we want it to.

    public void setGame(Game game) {
        this.game = game;
    }



    //##########################################################
    //This method below is what runs when a button is clicked. -Brooks
    //###########################################################
    @FXML
    private void handleQselect(ActionEvent event){
        Button used = (Button) event.getSource(); 
        String id = used.getId(); //retrieve the fxid I set for each button, this is how we are going to differentiate what button is used.
        System.out.println(id); //for debugging in the terminal
        game.showQuestionScene();
    }
}
