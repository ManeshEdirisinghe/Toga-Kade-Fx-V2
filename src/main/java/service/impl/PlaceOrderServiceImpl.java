package service.impl;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.CustomerDTO;
import model.dto.ItemDTO;
import model.dto.Orders;
import service.*;

public class PlaceOrderServiceImpl implements PlaceOrderService {

    ItemService itemService = new ItemServiceImpl();
    CustomerService customerService = new CustomerServiceImpl();
    OrderService OrderService = new OrderServiceImpl();
    OrderDetailsService orderDetailsService = new OrderDetailsServiceImpl();

    @Override
    public CustomerDTO getCustomer(String customerID) {
        return customerService.getCustomer(customerID);
    }

    @Override
    public ItemDTO searchItem(String itemCode, String description) {
        return itemService.searchItem(itemCode, description);
    }

    @Override
    public void placeOrder(Orders orders, ObservableList<CartItemDTO> cartItems) {
        OrderService.addOrder(orders);
        orderDetailsService.addOrderDetails(orders, cartItems);
    }
}
