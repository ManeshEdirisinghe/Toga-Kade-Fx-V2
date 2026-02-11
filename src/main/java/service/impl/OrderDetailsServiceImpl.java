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
    public void placeOrder(Orders orders, ObservableList<CartItemDTO> cartItemDTOS) {

        for (CartItemDTO item : cartItemDTOS){

            orderDetailsRepository.addOrderDetails(
                    new OrderDetails(
                            orders.getOrderID(),
                            item.getItemCode(),
                            item.getQuantity(),
                            item.getDiscount()
                    )
            );
        }
    }

}
