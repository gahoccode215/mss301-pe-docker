package com.se173451.msbrand.entity;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "Brand")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BrandID")
    private Integer brandId;

    @Column(name = "BrandName", length = 100)
    private String brandName;

    @Column(name = "CountryOfOrigin", length = 100)
    private String countryOfOrigin;
}
