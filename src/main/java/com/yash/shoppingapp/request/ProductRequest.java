package com.yash.shoppingapp.request;

import lombok.Data;

/**
 * Product create/update request.
 */
@Data
public class ProductRequest {
    private String name;
    private String description;
    private Double price;
    private Long categoryId;
    private byte[] image;
}
