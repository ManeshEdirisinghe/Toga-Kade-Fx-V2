package repository.impl;

import db.DBConnection;
import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.Orders;
import repository.OrderRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderRepositoryImpl implements OrderRepository {
    public void placeOrder(Orders orders, ObservableList<CartItemDTO> cartItemDTOS){
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            String sql = "INSERT INTO orders VALUES (?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setObject(1,orders.getOrderID());
            preparedStatement.setObject(2,orders.getOrderDate());
            preparedStatement.setObject(3,orders.getCustomerID());
            preparedStatement.executeUpdate();

        }catch (Exception e){
            System.out.println("Error");
        }

    }
}
