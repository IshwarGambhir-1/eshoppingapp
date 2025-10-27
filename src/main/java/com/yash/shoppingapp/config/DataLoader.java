package com.yash.shoppingapp.config;

import com.yash.shoppingapp.enums.Role;
import com.yash.shoppingapp.model.Category;
import com.yash.shoppingapp.model.Product;
import com.yash.shoppingapp.model.User;
import com.yash.shoppingapp.repository.CategoryRepository;
import com.yash.shoppingapp.repository.ProductRepository;
import com.yash.shoppingapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Bootstraps sample data.
 */
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final UserRepository userRepo;
    private final CategoryRepository catRepo;
    private final ProductRepository productRepo;

    @Override
    public void run(String... args) {
        if (userRepo.count() == 0) {
            User admin = User.builder().username("admin").email("admin@shop.com").role(Role.ADMIN).build();
            User user = User.builder().username("john").email("john@shop.com").role(Role.USER).build();
            userRepo.save(admin);
            userRepo.save(user);

            Category c1 = catRepo.save(Category.builder().name("Books").build());
            Category c2 = catRepo.save(Category.builder().name("Electronics").build());

            Product p1 = Product.builder()
                    .name("Spring in Action")
                    .description("Comprehensive Spring guide")
                    .price(499.0)
                    .category(c1)
                    .image(new byte[]{1,2,3})
                    .build();

            Product p2 = Product.builder()
                    .name("Headphones")
                    .description("Wireless headphones")
                    .price(1999.0)
                    .category(c2)
                    .image(new byte[]{4,5,6})
                    .build();

            productRepo.save(p1);
            productRepo.save(p2);
        }
    }
}
