package service;

import javafx.collections.ObservableList;
import model.dto.CartItemDTO;
import model.dto.ItemDTO;
import model.dto.Orders;

public interface ItemService {

    void addItemDetails(String itemCode, String description, String PackSize, double unitPrice, int qtyOnHand);

    void deleteItemDetails(String itemCode);

    void updateItemDetails(String itemCode, String description, String PackSize, double unitPrice, int qtyOnHand);

    ObservableList<ItemDTO> getAllItemDetails();

    ItemDTO searchItem(String itemCode, String description);

    void updateItemQuantity(Orders orders, ObservableList<CartItemDTO> cartItems);
}
