package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import bd.edu.seu.restaurant.model.LoginModel;
import bd.edu.seu.restaurant.service.LoginService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField customerNumberField;

    @FXML
    private PasswordField customerPassField;

    @FXML
    void customerLogin(ActionEvent event) {

        String num=customerNumberField.getText();
        String pass=customerPassField.getText();


//User user=new User(number,pass);
        LoginService loginService=new LoginService();
        LoginModel loginModel =loginService.login(num,pass);


        if(loginModel != null)
        {
            //HelloApplication.loggedUserModel = userModel;
            HelloApplication.changeScene("table-booking");
        }
        else
        {
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Failed to login");
            alert.showAndWait();
        }

        //HelloApplication.changeScene("table-booking");


    }
}
