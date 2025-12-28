package bd.edu.seu.restaurant.service;

import bd.edu.seu.restaurant.model.LoginModel;
import bd.edu.seu.restaurant.singleton.SingletonConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class LoginService {

    public boolean register(LoginModel loginModel) {
        try {
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();

            String query = "INSERT INTO loginuser VALUE('" + loginModel.getName() + "','" + loginModel.getNumber() + "','" + loginModel.getPassword() + "')";
            statement.execute(query);
            return true;

        } catch (SQLException ex) {
            ex.printStackTrace();

        }
        return false;

    }



    public LoginModel login(String number, String password) {
        try {
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();

            String query = "SELECT * FROM loginuser WHERE number='" + number + "' AND password='" + password + "'";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                String num = resultSet.getString("number");

                String name = resultSet.getString("name");
                System.out.println(number +"," +name);
                return new LoginModel(num, name);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

}
