package com.yash.shoppingapp.service;

import com.yash.shoppingapp.model.Category;

import java.util.List;

public interface CategoryService {
    Category create(Category c);
    Category update(Long id, Category c);
    void delete(Long id);
    Category get(Long id);
    List<Category> listAll();
}
