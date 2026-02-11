package service.impl;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.Orders;
import repository.OrderRepository;
import repository.impl.OrderRepositoryImpl;

public class OrderServiceImpl implements service.OrderService{
    OrderRepository orderRepository = new OrderRepositoryImpl();

    public void placeOrder(Orders orders, ObservableList<CartItemDTO> cartItemDTOS){
        orderRepository.placeOrder(orders,cartItemDTOS);

    }
}
