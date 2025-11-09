package com.se173451.msbrand.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Table(name = "BlindBoxes")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BlindBox {

    @Id
    @Column(name = "BlindBoxID")
    private Integer blindBoxId;

    @Column(name = "Name")
    private String name;

    @Column(name = "CategoryID")
    private Integer categoryId;

    @Column(name = "Rarity", length = 50)
    private String rarity;

    @Column(name = "Price", precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "ReleaseDate")
    private Date releaseDate;

    @Column(name = "Stock")
    private int stock;

    @ManyToOne
    @JoinColumn(name = "BrandID")
    private Brand brand;

}
