package com.yash.shoppingapp.service;

import com.yash.shoppingapp.model.Product;

import java.util.List;

public interface ProductService {
    Product create(Product p);
    Product update(Long id, Product p);
    void delete(Long id);
    Product get(Long id);
    List<Product> listAll();
}
