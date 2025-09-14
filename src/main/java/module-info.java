module com.example.crapsgame02 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.crapsgame02 to javafx.fxml;
    opens com.example.crapsgame02.controllers to javafx.fxml;
    exports com.example.crapsgame02;
}