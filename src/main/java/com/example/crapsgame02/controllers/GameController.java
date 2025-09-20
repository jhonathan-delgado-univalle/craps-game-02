package com.example.crapsgame02.controllers;

import com.example.crapsgame02.models.AlertBox;
import com.example.crapsgame02.models.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyEvent;


/**
 * This class is the Game Controller of Game view to handle events
 * @author Jhonathan Delgado
 * @version 1.0
 */
public class GameController {

    private Player player;

    /**
     * It's a Text area that show information about the game
     * @serial
     */
    @FXML
    private TextArea informationTextArea;

    @FXML
    private Button playButton;

    @FXML
    private Label nicknameLabel;

    /**
     * Control event to roll dices
     * @param event ActionEvent: it's a object that represent generated event
     */
    @FXML
    void onActionPlayButton(ActionEvent event) {
        String information = informationTextArea.getText();
        AlertBox alertBox = new AlertBox();
        alertBox.showAlertBox("FPOE Gr02", information, "Mañana");
        informationTextArea.setText(information + "\n Después de un clic\n");
    }

    @FXML
    void onKeyPressedTextArea(KeyEvent event) {
        System.out.println(event.getCode());
        System.out.println(event.getSource());
        System.out.println(event.getTarget());
        System.out.println(event.getEventType());
    }

    public void setPlayer(Player player) {
        this.player = player;
        this.nicknameLabel.setText(player.getNickname());
    }

}
