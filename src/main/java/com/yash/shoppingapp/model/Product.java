package com.yash.shoppingapp.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Product entity with image blob.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 2000)
    private String description;

    private Double price;

    @ManyToOne
    private Category category;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] image;
}
