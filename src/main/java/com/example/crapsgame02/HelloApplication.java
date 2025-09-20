package com.example.crapsgame02;

import com.example.crapsgame02.models.AlertBox;
import com.example.crapsgame02.views.GameView;
import com.example.crapsgame02.views.WelcomeView;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // stage.setTitle("Craps Game");

        /*
        Text text = new Text("Hello Craps Game!");
        VBox root = new VBox();
        root.getChildren().add(text);
        Scene scene = new Scene(root, 300, 400);

        Button button = new Button("Click me!");
        button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                AlertBox alertBox = new AlertBox();
                alertBox.showAlertBox("FPOE Gr02", "Holaaa", "Mañana");
            }
        });
        root.getChildren().add(button);

        stage.setScene(scene);
        stage.show();
        */

        /*
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/com/example/crapsgame02/game-view.fxml")
        );
        Parent root = fxmlLoader.load();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        */

        WelcomeView welcomeView = WelcomeView.getInstance();
        welcomeView.show();

    }

    public static void main(String[] args) {
        launch();
    }
}