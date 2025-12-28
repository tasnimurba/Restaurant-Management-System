package bd.edu.seu.restaurant.service;

import bd.edu.seu.restaurant.model.PaymentModel;
import bd.edu.seu.restaurant.singleton.SingletonConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class PaymentService
{

    public boolean InsertPayment(PaymentModel paymentModel) {
        try {
            Connection connection = SingletonConnection.getConnection();
            Statement statement = connection.createStatement();

            String query = "INSERT INTO payment VALUE('" + paymentModel.getMobile() + "','" + paymentModel.getService()+ "'," + paymentModel.getAmount() + ")";
            statement.execute(query);
            return true;

        } catch (SQLException ex) {
            ex.printStackTrace();

        }
        return false;

    }
}
