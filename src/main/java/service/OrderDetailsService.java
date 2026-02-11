package service;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.Orders;

public interface OrderDetailsService {
    void addOrderDetails(Orders orders, ObservableList<CartItemDTO> cartItems);
}
