package EJB;

import dao.OrderDAO;
import dao.ProductDAO;
import entity.Order;
import entity.Product;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;

@Stateless
public class MiniShopEJB {

    @EJB
    private ProductDAO productDAO;

    @EJB
    private OrderDAO orderDAO;

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public double getPrice(Long productId) {
        Product p = productDAO.findById(productId);
        if (p == null) {
            throw new IllegalArgumentException(
                "Produit non trouve : " + productId);
        }
        return p.getPurchaseCost();
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public String getDescription(Long productId) {
        Product p = productDAO.findById(productId);
        if (p == null) return "Produit inconnu";
        return p.getDescription();
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public Order checkout(double total) {
        Order order = new Order(total);
        return orderDAO.save(order);
    }
}