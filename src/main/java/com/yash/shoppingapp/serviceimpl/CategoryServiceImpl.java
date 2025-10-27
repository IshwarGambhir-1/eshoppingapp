package com.yash.shoppingapp.serviceimpl;

import com.yash.shoppingapp.exception.NotFoundException;
import com.yash.shoppingapp.model.Category;
import com.yash.shoppingapp.repository.CategoryRepository;
import com.yash.shoppingapp.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Category service.
 */
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public Category create(Category c) { return categoryRepository.save(c); }

    @Override
    public Category update(Long id, Category c) {
        Category existing = categoryRepository.findById(id).orElseThrow(() -> new NotFoundException("Category not found"));
        existing.setName(c.getName());
        return categoryRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) throw new NotFoundException("Category not found");
        categoryRepository.deleteById(id);
    }

    @Override
    public Category get(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new NotFoundException("Category not found"));
    }

    @Override
    public List<Category> listAll() { return categoryRepository.findAll(); }
}
