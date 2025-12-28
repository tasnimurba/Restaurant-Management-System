package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import bd.edu.seu.restaurant.model.AdminLoginModel;
import bd.edu.seu.restaurant.service.AdminLoginService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginAdminController {

    @FXML
    private TextField adminNumberField;

    @FXML
    private PasswordField adminPassField;

    @FXML
    void adminLogin(ActionEvent event)
    {

        String num=adminNumberField.getText();
        String pass=adminPassField.getText();


        System.out.println(num+","+pass);
        AdminLoginService adminLoginService=new AdminLoginService();
        AdminLoginModel adminLoginModel =adminLoginService.adminInfo(num,pass);
        System.out.println("1");

        if(adminLoginModel != null)
        {
            HelloApplication.changeScene("info-table");
        }
        else
        {
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Failed to login");
            alert.showAndWait();
        }

    }


        //HelloApplication.changeScene("info-table");

    }

