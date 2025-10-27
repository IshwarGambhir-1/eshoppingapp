package com.yash.shoppingapp.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Category entity.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
