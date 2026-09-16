package dao;

import entity.Product;

public interface ProductDAO {
    Product findById(Long id);
}