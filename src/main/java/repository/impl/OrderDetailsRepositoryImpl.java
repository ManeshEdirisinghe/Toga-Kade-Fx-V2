package repository.impl;

import model.dto.OrderDetails;
import repository.OrderDetailsRepository;
import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrderDetailsRepositoryImpl implements OrderDetailsRepository {


    @Override
    public void addOrderDetails(OrderDetails orderDetails) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            String sql = "INSERT INTO orderdetail VALUES (?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setObject(1, orderDetails.getOrderID());
            preparedStatement.setObject(2, orderDetails.getItemCode());
            preparedStatement.setObject(3, orderDetails.getOrderQty());
            preparedStatement.setObject(4, orderDetails.getDiscount());

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
