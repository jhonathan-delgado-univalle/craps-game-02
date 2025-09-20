package com.example.crapsgame02.views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class WelcomeView extends Stage {

    public WelcomeView() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/com/example/crapsgame02/welcome-view.fxml")
        );
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root);
        this.setScene(scene);
        this.setTitle("Craps Game");
        this.getIcons().add(new Image(
                getClass().getResourceAsStream("/com/example/crapsgame02/images/favicon.png")
        ));
    }

    public static WelcomeView getInstance() throws IOException {
        if (WelcomeView.WelcomeViewHolder.INSTANCE == null) {
            WelcomeView.WelcomeViewHolder.INSTANCE = new WelcomeView();
        }
        return WelcomeView.WelcomeViewHolder.INSTANCE;
    }

    private static class WelcomeViewHolder {
        private static WelcomeView INSTANCE = null;
    }

}
