package com.example.crapsgame02.controllers;

import com.example.crapsgame02.models.Player;
import com.example.crapsgame02.views.GameView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class WelcomeController {

    @FXML
    private TextField nicknameTextField;

    @FXML
    void onActionStartButton(ActionEvent event) throws IOException {
        String nickname = nicknameTextField.getText();
        Player player = new Player();
        player.setNickname(nickname);
        GameView gameView = GameView.getInstance();
        gameView.show();

        // Close stage
        Node source = (Node)event.getSource();
        Stage stage = (Stage)source.getScene().getWindow();
        stage.close();

        GameController gameController = gameView.getGameController();
        gameController.setPlayer(player);
    }

}
