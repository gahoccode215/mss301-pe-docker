package com.se173451.msblindbox.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlindBoxResponse {
    private Integer blindBoxId;
    private String name;
    private Integer categoryId;
    private String categoryName;
    private Integer brandId;
    private String rarity;
    private BigDecimal price;
    private Date releaseDate;
    private int stock;
}
