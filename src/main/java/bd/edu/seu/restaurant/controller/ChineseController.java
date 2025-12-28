package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;

public class ChineseController

{
    @FXML
    void home(MouseEvent event)
    {
        HelloApplication.changeScene("front-page");


    }

}
