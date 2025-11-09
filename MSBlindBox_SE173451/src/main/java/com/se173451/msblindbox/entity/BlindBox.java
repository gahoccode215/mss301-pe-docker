package com.se173451.msblindbox.entity;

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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BlindBoxID")
    private Integer blindBoxId;

    @Column(name = "Name")
    private String name;

    @ManyToOne
    @JoinColumn(name = "CategoryID")
    private BlindBoxCategory blindBoxCategory;

    @Column(name = "BrandID")
    private Integer brandId;

    @Column(name = "Rarity", length = 50)
    private String rarity;

    @Column(name = "Price", precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "ReleaseDate")
    private Date releaseDate;

    @Column(name = "Stock")
    private int stock;




}
