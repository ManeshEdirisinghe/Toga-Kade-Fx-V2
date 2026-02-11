package repository;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.Orders;

public interface OrderRepository {
    void placeOrder(Orders orders, ObservableList<CartItemDTO> cartItemDTOS);
}
