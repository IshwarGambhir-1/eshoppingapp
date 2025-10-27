package com.yash.shoppingapp.response;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Product response to avoid returning blob.
 */
@Data
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Long categoryId;
}
