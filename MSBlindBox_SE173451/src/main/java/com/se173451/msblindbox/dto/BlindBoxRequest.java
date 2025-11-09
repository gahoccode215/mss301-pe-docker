package com.se173451.msblindbox.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlindBoxRequest {

    @NotNull(message = "CategoryID is required")
    private Integer categoryId;

    @NotNull(message = "BrandID is required")
    private Integer brandId;

    @NotBlank(message = "Name is required")
    @Size(min = 11, message = "Name must be greater than 10 characters")
    private String name;

    @NotBlank(message = "Rarity is required")
    private String rarity;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;

    @Min(value = 1, message = "Stock must be >= 1")
    @Max(value = 100, message = "Stock must be <= 100")
    private int stock;
}
