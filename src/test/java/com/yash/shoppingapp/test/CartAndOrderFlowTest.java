package com.yash.shoppingapp.test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration test for cart and order flow.
 */
@SpringBootTest
@AutoConfigureMockMvc
public class CartAndOrderFlowTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void addToCart_thenCheckout_shouldCreateOrder() throws Exception {
        // Add item to cart
        String addToCartJson = "{ \"userId\": 1, \"productId\": 2, \"quantity\": 2 }";

        mockMvc.perform(post("/api/cart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(addToCartJson))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.quantity").value(2));

        // Checkout cart
        String checkoutJson = "{ \"userId\": 1 }";

        mockMvc.perform(post("/api/orders/checkout")
                .contentType(MediaType.APPLICATION_JSON)
                .content(checkoutJson))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("PENDING"))
            .andExpect(jsonPath("$.totalAmount").exists());
    }
}
