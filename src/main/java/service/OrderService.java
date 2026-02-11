package service;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.Orders;

public interface OrderService {
    void placeOrder(Orders orders, ObservableList<CartItemDTO> cartItems);
}
