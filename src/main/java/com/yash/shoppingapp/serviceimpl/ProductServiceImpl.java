package com.yash.shoppingapp.serviceimpl;

import com.yash.shoppingapp.exception.NotFoundException;
import com.yash.shoppingapp.model.Product;
import com.yash.shoppingapp.repository.ProductRepository;
import com.yash.shoppingapp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Product service.
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repo;

    @Override
    public Product create(Product p) { return repo.save(p); }

    @Override
    public Product update(Long id, Product p) {
        Product ex = repo.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
        ex.setName(p.getName());
        ex.setDescription(p.getDescription());
        ex.setPrice(p.getPrice());
        ex.setCategory(p.getCategory());
        if (p.getImage() != null) ex.setImage(p.getImage());
        return repo.save(ex);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Product not found");
        repo.deleteById(id);
    }

    @Override
    public Product get(Long id) { return repo.findById(id).orElseThrow(() -> new NotFoundException("Product not found")); }

    @Override
    public List<Product> listAll() { return repo.findAll(); }
}
