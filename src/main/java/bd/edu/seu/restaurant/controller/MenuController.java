package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;

public class MenuController
{

    @FXML
    void chinese(MouseEvent event) {
        HelloApplication.changeScene("chinese");


    }

    @FXML
    void indian(MouseEvent event) {
        HelloApplication.changeScene("indian");
    }


    @FXML
    void maxican(MouseEvent event) {
        HelloApplication.changeScene("maxican");
    }


    @FXML
    void home(MouseEvent event)
    {
        HelloApplication.changeScene("front-page");


    }

}

