package dao;

import entity.Order;
import jakarta.ejb.Stateless;
import jakarta.persistence.*;

@Stateless
public class OrderDAOImpl implements OrderDAO {

    @PersistenceContext(unitName = "MiniShopPU")
    private EntityManager em;

    @Override
    public Order save(Order order) {
        em.persist(order);
        return order;
    }
}