package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import bd.edu.seu.restaurant.model.BookTableModel;
import bd.edu.seu.restaurant.service.BookingInfoService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class TableBookingController implements Initializable {

    @FXML
    private DatePicker dateBook;

    @FXML
    private TextField nameBook;

    @FXML
    private TextField numberBook;

    @FXML
    private TextField priceBook;

    @FXML
    private ChoiceBox<String> qualityBook;

    @FXML
    private TextField quantityBook;

    @FXML
    void pay(ActionEvent event)
    {
        String name=nameBook.getText();
        String type=qualityBook.getValue();
        int quantity= Integer.parseInt(quantityBook.getText());
        String mobile=numberBook.getText();
        String date=dateBook.getValue().toString();
        double price= Double.parseDouble(priceBook.getText());


        //to sum prices
        BookTableModel bookModel=new BookTableModel(mobile,type,date,quantity,price,name);
        HelloApplication.totalPrice=bookModel;
////


        BookTableModel bookTableModel=new BookTableModel(mobile,type,date,quantity,price,name);
        HelloApplication.user=bookTableModel;


//service
        BookingInfoService bookingInfoService=new BookingInfoService();
        boolean isBooked= bookingInfoService.bookTableNow(bookTableModel);



        if(isBooked)
        {
            // HelloApplication.changeScene("payment");
            HelloApplication.changeScene("payment");

        }
        else {
            Alert alert=new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Failed to go to payment scene");
            alert.showAndWait();


        }

//////////



        //HelloApplication.changeScene("payment");


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle)
    {
        System.out.println("initializing");


//choicebox
        ObservableList<String> bookType= FXCollections.observableArrayList();

        bookType.add("Nachos especiales (bean)TK. 480");
        bookType.add("Nachos especiales (beef)TK. 780");
        bookType.add("Nachos especiales (Chicken)TK. 690");
        bookType.add("Kung Pao Chicken TK 400");
        bookType.add("Mapo Tofu TK 860");
        bookType.add("Char Siu TK 680");
        bookType.add("Tandoori Chicken TK 600");
        bookType.add("Malabar Fish Curry TK 800");
        bookType.add("Butter Chicken TK 880");



        qualityBook.setItems(bookType);

    }
}
