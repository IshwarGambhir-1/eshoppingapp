package com.yash.shoppingapp.controller;

import com.yash.shoppingapp.exception.NotFoundException;
import com.yash.shoppingapp.model.Category;
import com.yash.shoppingapp.model.Product;
import com.yash.shoppingapp.repository.CategoryRepository;
import com.yash.shoppingapp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Product endpoints. Admin endpoints require X-ROLE: ADMIN header.
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final CategoryRepository categoryRepo;

    private void requireAdmin(String roleHeader) {
        if (!"ADMIN".equalsIgnoreCase(roleHeader)) throw new IllegalArgumentException("Admin role required");
    }

    @GetMapping
    public List<Product> list() { return productService.listAll(); }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) { return productService.get(id); }

    @PostMapping
    public Product create(@RequestHeader(value = "X-ROLE", required = false) String role,
                          @RequestBody Product p) {
        requireAdmin(role);
        if (p.getCategory() != null && p.getCategory().getId() != null) {
            Category cat = categoryRepo.findById(p.getCategory().getId()).orElseThrow(() -> new NotFoundException("Category not found"));
            p.setCategory(cat);
        }
        return productService.create(p);
    }

    @PutMapping("/{id}")
    public Product update(@RequestHeader(value = "X-ROLE", required = false) String role,
                          @PathVariable Long id,
                          @RequestBody Product p) {
        requireAdmin(role);
        return productService.update(id, p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@RequestHeader(value = "X-ROLE", required = false) String role,
                                       @PathVariable Long id) {
        requireAdmin(role);
        productService.delete(id);
        return ResponseEntity.ok().build();
    }
}
