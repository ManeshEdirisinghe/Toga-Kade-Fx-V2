package repository;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.OrderDetails;
import model.dto.Orders;

public interface OrderDetailsRepository {
    void addOrderDetails(OrderDetails orderDetails);
}
