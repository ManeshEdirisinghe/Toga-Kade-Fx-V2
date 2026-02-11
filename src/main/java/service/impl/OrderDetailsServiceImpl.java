package service.impl;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.OrderDetails;
import model.dto.Orders;
import repository.ItemRepository;
import repository.OrderDetailsRepository;
import repository.impl.OrderDetailsRepositoryImpl;
import service.OrderDetailsService;


public class OrderDetailsServiceImpl implements OrderDetailsService {

    OrderDetailsRepository orderDetailsRepository = new OrderDetailsRepositoryImpl();
    ItemRepository itemRepository = new repository.impl.ItemRepositoryImpl();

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

            itemRepository.updateStock(cartItem.getItemCode(), cartItem.getQuantity());

        }
    }

}


