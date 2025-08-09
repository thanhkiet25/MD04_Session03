package com.dao;

import com.entity.Product;

import java.util.List;

public interface ProductDao {
    List<Product> findAll();
    boolean save(Product product);
    boolean update(Product product);
    Product findById(int id);
    boolean delete(int id);
}
