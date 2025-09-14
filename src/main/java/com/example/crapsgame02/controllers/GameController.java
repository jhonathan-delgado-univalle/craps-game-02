package com.example.crapsgame02.controllers;

import com.example.crapsgame02.models.AlertBox;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyEvent;

public class GameController {

    @FXML
    private TextArea informationTextArea;

    @FXML
    private Button playButton;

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

}
