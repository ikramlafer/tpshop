package dao;

import entity.Order;

public interface OrderDAO {
    Order save(Order order);
}