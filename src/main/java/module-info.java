module bd.edu.seu.restaurant {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens bd.edu.seu.restaurant to javafx.fxml;
    exports bd.edu.seu.restaurant;
    exports bd.edu.seu.restaurant.controller;
    opens bd.edu.seu.restaurant.controller to javafx.fxml;
    exports bd.edu.seu.restaurant.model;
    opens bd.edu.seu.restaurant.model to javafx.fxml;
}