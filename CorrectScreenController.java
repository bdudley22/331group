
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;


public class CorrectScreenController {
    //reference to the game driver, that will hold questions, player stats etc.. whatever we want it to.
    private Game game;
    public void setGame(Game game) {
        this.game = game;
    }

    @FXML
    private void CorrectButton(ActionEvent event){
        Button used = (Button) event.getSource();
        String id = used.getId(); //retrieve the fxid I set for each button, this is how we are going to differentiate what button is used.
        System.out.println(id); //for debugging in the terminal
        game.showJeopardyBoard(); //opens back up the jeopardy board
    }
}














