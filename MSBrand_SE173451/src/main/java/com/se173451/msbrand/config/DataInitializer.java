package com.se173451.msbrand.config;

import com.se173451.msbrand.entity.BlindBox;
import com.se173451.msbrand.entity.Brand;
import com.se173451.msbrand.repository.BlindBoxRepository;
import com.se173451.msbrand.repository.BrandRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final BrandRepository brandRepository;
    private final BlindBoxRepository blindBoxRepository;

    @Override
    public void run(String... args) throws Exception {
        if (brandRepository.count() > 0) {
            log.info("Brand database already initialized. Skipping data initialization.");
            return;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

        // Initialize Brands
        List<Brand> brands = List.of(
                Brand.builder()
                        .brandName("POP MART")
                        .countryOfOrigin("China")
                        .build(),

                Brand.builder()
                        .brandName("Funko")
                        .countryOfOrigin("USA")
                        .build(),

                Brand.builder()
                        .brandName("Kidrobot")
                        .countryOfOrigin("USA")
                        .build()
        );

        brandRepository.saveAll(brands);
        log.info("Initialized " + brands.size() + " brands.");

        // Lấy Brand qua ID
        Brand popMart = brandRepository.findById(1)
                .orElseThrow(() -> new RuntimeException("Brand ID 1 not found"));
        Brand funko = brandRepository.findById(2)
                .orElseThrow(() -> new RuntimeException("Brand ID 2 not found"));
        Brand kidrobot = brandRepository.findById(3)
                .orElseThrow(() -> new RuntimeException("Brand ID 3 not found"));

        // Initialize BlindBoxes
        List<BlindBox> blindBoxes = List.of(
                BlindBox.builder()
                        .blindBoxId(1)
                        .name("Mystic Creatures Series 1")
                        .categoryId(1)
                        .brand(popMart)
                        .rarity("Rare")
                        .price(new BigDecimal("29.99"))
                        .releaseDate(dateFormat.parse("1/15/2024"))
                        .stock(150)
                        .build(),

                BlindBox.builder()
                        .blindBoxId(2)
                        .name("Cyberpunk Warriors")
                        .categoryId(2)
                        .brand(funko)
                        .rarity("Ultra Rare")
                        .price(new BigDecimal("49.99"))
                        .releaseDate(dateFormat.parse("11/20/2023"))
                        .stock(75)
                        .build(),

                BlindBox.builder()
                        .blindBoxId(3)
                        .name("Fantasy Legends")
                        .categoryId(1)
                        .brand(popMart)
                        .rarity("Common")
                        .price(new BigDecimal("19.99"))
                        .releaseDate(dateFormat.parse("2/10/2024"))
                        .stock(200)
                        .build(),

                BlindBox.builder()
                        .blindBoxId(4)
                        .name("Space Explorers")
                        .categoryId(3)
                        .brand(kidrobot)
                        .rarity("Epic")
                        .price(new BigDecimal("59.99"))
                        .releaseDate(dateFormat.parse("12/5/2023"))
                        .stock(50)
                        .build(),

                BlindBox.builder()
                        .blindBoxId(5)
                        .name("Neon Anime Stars")
                        .categoryId(4)
                        .brand(popMart)
                        .rarity("Legendary")
                        .price(new BigDecimal("99.99"))
                        .releaseDate(dateFormat.parse("3/1/2024"))
                        .stock(25)
                        .build(),

                BlindBox.builder()
                        .blindBoxId(6)
                        .name("Retro Arcade Heroes")
                        .categoryId(2)
                        .brand(funko)
                        .rarity("Common")
                        .price(new BigDecimal("24.99"))
                        .releaseDate(dateFormat.parse("1/30/2024"))
                        .stock(180)
                        .build(),

                BlindBox.builder()
                        .blindBoxId(7)
                        .name("Mythical Beasts Collection")
                        .categoryId(1)
                        .brand(kidrobot)
                        .rarity("Ultra Rare")
                        .price(new BigDecimal("54.99"))
                        .releaseDate(dateFormat.parse("10/10/2023"))
                        .stock(60)
                        .build(),

                BlindBox.builder()
                        .blindBoxId(8)
                        .name("Superhero Legends")
                        .categoryId(3)
                        .brand(funko)
                        .rarity("Rare")
                        .price(new BigDecimal("39.99"))
                        .releaseDate(dateFormat.parse("2/20/2024"))
                        .stock(120)
                        .build(),

                BlindBox.builder()
                        .blindBoxId(9)
                        .name("Steampunk")
                        .categoryId(2)
                        .brand(kidrobot)
                        .rarity("Epic")
                        .price(new BigDecimal("69.99"))
                        .releaseDate(dateFormat.parse("12/15/2023"))
                        .stock(40)
                        .build()
        );

        blindBoxRepository.saveAll(blindBoxes);
        log.info("Initialized " + blindBoxes.size() + " blind boxes.");
    }
}
