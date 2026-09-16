package EJB;

import jakarta.ejb.Stateful;
import java.util.ArrayList;
import java.util.List;
import model.CartItem;

@Stateful
public class MiniShopFull {

    private double total = 0;
    private List<CartItem> cartItems = new ArrayList<>();

    public void addProduct(Long productId, String description,
                           double price, int quantity) {
        if (description == null) {
            description = "Produit ID=" + productId;
        }
        for (CartItem item : cartItems) {
            if (item.getProductId().equals(productId)) {
                item.addQuantity(quantity);
                total += price * quantity;
                return;
            }
        }
        cartItems.add(new CartItem(productId, description,
                                   price, quantity));
        total += price * quantity;
    }

    public List<CartItem> getCartItems() { return cartItems; }
    public double getTotal() { return total; }

    public void reset() {
        total = 0;
        cartItems.clear();
    }
}