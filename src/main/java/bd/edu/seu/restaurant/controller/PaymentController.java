package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import bd.edu.seu.restaurant.model.PaymentModel;
import bd.edu.seu.restaurant.service.PaymentService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.ResourceBundle;

public class PaymentController implements Initializable
{
    @FXML
    private Label nameLabel;

    @FXML
    private Label priceLabel;

    @FXML
    private TextField priceField;

    @FXML
    private TextField mobileField;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
       nameLabel.setText(HelloApplication.user.getName());
       priceLabel.setText(String.valueOf(HelloApplication.user.getTotalPrice()));

    }



    @FXML
    void payToBook(ActionEvent event)
    {


        {
            String mobile=mobileField.getText();
            String amount=priceField.getText();

            PaymentService paymentService=new PaymentService();
            boolean isInserted=paymentService.InsertPayment(new PaymentModel(mobile,"pay in bkash",amount));

            if(isInserted)
            {
                Alert alert=new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setContentText("payment successful");
                alert.showAndWait();
            }
            else {
                Alert alert=new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Failed to pay");
                alert.showAndWait();
            }
        }
      //HelloApplication.changeScene("front-page");

    }


    @FXML
    void home(MouseEvent event)
    {
        HelloApplication.changeScene("front-page");


    }



}
