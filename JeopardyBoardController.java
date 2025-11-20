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
        String id = used.getId();
        System.out.println(id);

        game.setLastClickedButton(used); // ✅ Store the last clicked button
        game.showQuestionScene();
    }
}
