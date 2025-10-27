package com.yash.shoppingapp.controller;

import com.yash.shoppingapp.model.Category;
import com.yash.shoppingapp.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Category endpoints.
 */
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    private void requireAdmin(String roleHeader) {
        if (!"ADMIN".equalsIgnoreCase(roleHeader)) throw new IllegalArgumentException("Admin role required");
    }

    @GetMapping
    public List<Category> list() { return categoryService.listAll(); }

    @GetMapping("/{id}")
    public Category get(@PathVariable Long id) { return categoryService.get(id); }

    @PostMapping
    public Category create(@RequestHeader(value = "X-ROLE", required = false) String role,
                           @RequestBody Category c) {
        requireAdmin(role);
        return categoryService.create(c);
    }

    @PutMapping("/{id}")
    public Category update(@RequestHeader(value = "X-ROLE", required = false) String role,
                           @PathVariable Long id,
                           @RequestBody Category c) {
        requireAdmin(role);
        return categoryService.update(id, c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@RequestHeader(value = "X-ROLE", required = false) String role,
                                       @PathVariable Long id) {
        requireAdmin(role);
        categoryService.delete(id);
        return ResponseEntity.ok().build();
    }
}
