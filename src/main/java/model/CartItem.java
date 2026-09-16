package model;

import java.io.Serializable;

public class CartItem implements Serializable {

    private Long productId;
    private String description;
    private double price;
    private int quantity;

    public CartItem(Long productId, String description,
                    double price, int quantity) {
        this.productId = productId;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    public Long getProductId() { return productId; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void addQuantity(int q) { this.quantity += q; }

    public double getSubTotal() {
        return price * quantity;
    }
}