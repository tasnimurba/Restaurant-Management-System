package bd.edu.seu.restaurant.service;

import bd.edu.seu.restaurant.model.BookTableModel;
import bd.edu.seu.restaurant.singleton.SingletonConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BookingInfoService
{
    public boolean bookTableNow(BookTableModel bookTableModel) {
        try {
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();

            String query = "INSERT INTO bookinginfo VALUE('" + bookTableModel.getName() + "','" + bookTableModel.getCustomerNumber() + "','" + bookTableModel.getQuality() + "','" + bookTableModel.getQuantity() + "','" + bookTableModel.getDate()+ "','" + bookTableModel.getPrice() + "')";
            statement.execute(query);
            return true;

        } catch (SQLException ex) {
            ex.printStackTrace();

        }
        return false;

    }



    public List<BookTableModel> getBookTableDetails() {
        List<BookTableModel> tableBookingList = new ArrayList<>();

        try {
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();

            String query = "SELECT * FROM bookinginfo;";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {

                String name = resultSet.getString("name");
                String number = resultSet.getString("number");
                String quality = resultSet.getString("quality");
                int quantity = resultSet.getInt("quantity");

                double price = resultSet.getDouble("price");
                String date = resultSet.getString("date");


                BookTableModel bookTableModel = new BookTableModel(number,quality,date,quantity,price,name);
                tableBookingList.add(bookTableModel);

            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return tableBookingList;


    }

}
