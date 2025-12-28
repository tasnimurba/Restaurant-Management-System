package bd.edu.seu.restaurant.controller;

import bd.edu.seu.restaurant.HelloApplication;
import bd.edu.seu.restaurant.model.BookTableModel;
import bd.edu.seu.restaurant.service.BookingInfoService;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class InfoTableController implements Initializable {

    @FXML
    private TableView<BookTableModel> infoTable;
    @FXML
    private TableColumn<BookTableModel, Number> priceColumn;

    @FXML
    private TableColumn<BookTableModel, String> dateColumn;

    @FXML
    private TableColumn<BookTableModel, String> numberColumn;


    @FXML
    private TableColumn<BookTableModel, String> nameColumn;


    @FXML
    private TableColumn<BookTableModel, String> qualityColumn;

    @FXML
    private TableColumn<BookTableModel, Number> quantityColumn;


    ObservableList<BookTableModel> bookTableModelObservableList;  //bahire declare

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        nameColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getName()));
        qualityColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getQuality()));
        dateColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getDate()));
        quantityColumn.setCellValueFactory(cell->new SimpleIntegerProperty(cell.getValue().getQuantity()));
        priceColumn.setCellValueFactory(cell->new SimpleDoubleProperty(cell.getValue().getPrice()));
        numberColumn.setCellValueFactory(cell->new SimpleStringProperty(cell.getValue().getCustomerNumber()));



        //ObservableList<BookRoomModel> /////coz bahire already declared
        bookTableModelObservableList= FXCollections.observableArrayList();

        //from database
        BookingInfoService bookingInfoService=new BookingInfoService();
        List<BookTableModel> detailList=bookingInfoService.getBookTableDetails();
        bookTableModelObservableList.addAll(detailList);//////bahire declare
        //

        infoTable.setItems(bookTableModelObservableList);
    }

    @FXML
    void home(MouseEvent event)
    {
        HelloApplication.changeScene("front-page");


    }

}

