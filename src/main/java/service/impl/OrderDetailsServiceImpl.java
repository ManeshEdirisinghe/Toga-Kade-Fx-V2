package service.impl;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.OrderDetails;
import model.dto.Orders;
import repository.OrderDetailsRepository;
import repository.impl.OrderDetailsRepositoryImpl;
import service.OrderDetailsService;


public class OrderDetailsServiceImpl implements OrderDetailsService {

    OrderDetailsRepository orderDetailsRepository = new OrderDetailsRepositoryImpl();

    @Override
    public void addOrderDetails(Orders orders, ObservableList<CartItemDTO> cartItems) {

        for (CartItemDTO cartItem : cartItems) {
            orderDetailsRepository.addOrderDetails(
                    new OrderDetails(
                            orders.getOrderID(),
                            cartItem.getItemCode(),
                            cartItem.getQuantity(),
                            cartItem.getDiscount()
                    )
            );

        }
    }

}
