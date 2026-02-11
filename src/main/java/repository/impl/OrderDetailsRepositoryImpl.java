package repository.impl;

import db.DBConnection;
import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.OrderDetails;
import model.dto.Orders;
import repository.OrderDetailsRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderDetailsRepositoryImpl implements OrderDetailsRepository {
    @Override
    public void addOrderDetails(OrderDetails orderDetails) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            String sql = "INSERT INTO orderdetail VALUES (?,?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setObject(1,orderDetails.getOrderID());
            preparedStatement.setObject(2,orderDetails.getItemCode());
            preparedStatement.setObject(3,orderDetails.getOrderQty());
            preparedStatement.setObject(4,orderDetails.getDiscount());

            preparedStatement.executeUpdate();

        }catch (Exception e){
            System.out.println("Error");
        }


    }
}
