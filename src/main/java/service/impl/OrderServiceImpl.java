package service.impl;

import model.dto.Orders;
import repository.OrderRepository;
import repository.impl.OrderRepositoryImpl;
import service.OrderService;

public class OrderServiceImpl implements OrderService {
    OrderRepository orderRepository = new OrderRepositoryImpl();


    @Override
    public void addOrder(Orders orders) {
        orderRepository.addOrder(orders);
    }
}
