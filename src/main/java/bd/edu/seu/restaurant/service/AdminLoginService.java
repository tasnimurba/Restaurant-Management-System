package bd.edu.seu.restaurant.service;

import bd.edu.seu.restaurant.model.AdminLoginModel;
import bd.edu.seu.restaurant.singleton.SingletonConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class AdminLoginService
{
    public AdminLoginModel adminInfo(String number, String password) {
        try {
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();

            String query = "SELECT * FROM admininfo WHERE number='" + number + "' AND password='" + password + "'";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                String numberOfAdmin = resultSet.getString("number");

                String passOfAdmin = resultSet.getString("password");

                return new AdminLoginModel(numberOfAdmin,passOfAdmin);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
