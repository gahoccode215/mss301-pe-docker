package com.se173451.msblindbox.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "BlindBoxCategories")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BlindBoxCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CategoryID")
    private Integer categoryId;

    @Column(name = "CategoryName")
   private String categoryName;

    @Column(name = "Description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "RarityLevel", length = 50)
    private String rarityLevel;

    @Column(name = "PriceRange", length = 100)
    private String priceRange;

}
