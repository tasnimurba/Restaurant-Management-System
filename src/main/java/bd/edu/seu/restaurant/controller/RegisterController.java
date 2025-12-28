package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import bd.edu.seu.restaurant.model.LoginModel;
import bd.edu.seu.restaurant.service.LoginService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {

    @FXML
    private TextField signNameField;

    @FXML
    private TextField signNumberField;

    @FXML
    private PasswordField signPassField;

    @FXML
    void signUp(ActionEvent event) {


        String name=signNameField.getText();
        String number=signNumberField.getText();
        String passRegister=signPassField.getText();




        LoginModel loginModel =new LoginModel(name,number,passRegister);
        LoginService loginService=new LoginService();
        boolean isSigned = loginService.register(loginModel);

        if(isSigned)
        {
            HelloApplication.changeScene("login");
        }
        else {
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Failed to sign up");
            alert.showAndWait();
        }

        //HelloApplication.changeScene("login");
    }

}
