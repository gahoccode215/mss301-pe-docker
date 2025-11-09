package com.se173451.msblindbox.config;

import com.se173451.msblindbox.entity.BlindBox;
import com.se173451.msblindbox.entity.BlindBoxCategory;
import com.se173451.msblindbox.repository.BlindBoxCategoryRepository;
import com.se173451.msblindbox.repository.BlindBoxRepository;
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
    private final BlindBoxCategoryRepository categoryRepository;
    private final BlindBoxRepository blindBoxRepository;

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() > 0) {
            log.info("BlindBox database already initialized. Skipping data initialization.");
            return;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

        // Initialize Categories
        List<BlindBoxCategory> categories = List.of(
                BlindBoxCategory.builder()
                        .categoryName("Fantasy")
                        .description("Mystical creatures, wizards, and legendary beings.")
                        .rarityLevel("Common to Ultra Rare")
                        .priceRange("$10 - $60")
                        .build(),

                BlindBoxCategory.builder()
                        .categoryName("Gaming")
                        .description("Blind boxes featuring characters from popular video games.")
                        .rarityLevel("Common to Epic")
                        .priceRange("$25 - $70")
                        .build(),

                BlindBoxCategory.builder()
                        .categoryName("Sci-Fi")
                        .description("Space, futuristic themes, and robotic collectibles.")
                        .rarityLevel("Rare to Legendary")
                        .priceRange("$30 - $80")
                        .build(),

                BlindBoxCategory.builder()
                        .categoryName("Anime")
                        .description("Popular anime characters and themed mystery figures.")
                        .rarityLevel("Common to Legendary")
                        .priceRange("$15 - $100")
                        .build(),

                BlindBoxCategory.builder()
                        .categoryName("Steampunk")
                        .description("Victorian-era inspired mechanical and fantasy figures.")
                        .rarityLevel("Rare to Epic")
                        .priceRange("$100 - $190")
                        .build()
        );

        categoryRepository.saveAll(categories);
        log.info("Initialized " + categories.size() + " categories.");

        // Lấy Category qua ID
        BlindBoxCategory fantasy = categoryRepository.findById(1)
                .orElseThrow(() -> new RuntimeException("Category ID 1 not found"));
        BlindBoxCategory gaming = categoryRepository.findById(2)
                .orElseThrow(() -> new RuntimeException("Category ID 2 not found"));
        BlindBoxCategory sciFi = categoryRepository.findById(3)
                .orElseThrow(() -> new RuntimeException("Category ID 3 not found"));
        BlindBoxCategory anime = categoryRepository.findById(4)
                .orElseThrow(() -> new RuntimeException("Category ID 4 not found"));

        // Initialize BlindBoxes
        List<BlindBox> blindBoxes = List.of(
                BlindBox.builder()
                        .name("Mystic Creatures Series 1")
                        .blindBoxCategory(fantasy)
                        .brandId(1)
                        .rarity("Rare")
                        .price(new BigDecimal("29.99"))
                        .releaseDate(dateFormat.parse("1/15/2024"))
                        .stock(150)
                        .build(),

                BlindBox.builder()
                        .name("Cyberpunk Warriors")
                        .blindBoxCategory(gaming)
                        .brandId(2)
                        .rarity("Ultra Rare")
                        .price(new BigDecimal("49.99"))
                        .releaseDate(dateFormat.parse("11/20/2023"))
                        .stock(75)
                        .build(),

                BlindBox.builder()
                        .name("Fantasy Legends")
                        .blindBoxCategory(fantasy)
                        .brandId(1)
                        .rarity("Common")
                        .price(new BigDecimal("19.99"))
                        .releaseDate(dateFormat.parse("2/10/2024"))
                        .stock(200)
                        .build(),

                BlindBox.builder()
                        .name("Space Explorers")
                        .blindBoxCategory(sciFi)
                        .brandId(3)
                        .rarity("Epic")
                        .price(new BigDecimal("59.99"))
                        .releaseDate(dateFormat.parse("12/5/2023"))
                        .stock(50)
                        .build(),

                BlindBox.builder()
                        .name("Neon Anime Stars")
                        .blindBoxCategory(anime)
                        .brandId(1)
                        .rarity("Legendary")
                        .price(new BigDecimal("99.99"))
                        .releaseDate(dateFormat.parse("3/1/2024"))
                        .stock(25)
                        .build(),

                BlindBox.builder()
                        .name("Retro Arcade Heroes")
                        .blindBoxCategory(gaming)
                        .brandId(2)
                        .rarity("Common")
                        .price(new BigDecimal("24.99"))
                        .releaseDate(dateFormat.parse("1/30/2024"))
                        .stock(180)
                        .build(),

                BlindBox.builder()
                        .name("Mythical Beasts Collection")
                        .blindBoxCategory(fantasy)
                        .brandId(3)
                        .rarity("Ultra Rare")
                        .price(new BigDecimal("54.99"))
                        .releaseDate(dateFormat.parse("10/10/2023"))
                        .stock(60)
                        .build(),

                BlindBox.builder()
                        .name("Superhero Legends")
                        .blindBoxCategory(sciFi)
                        .brandId(2)
                        .rarity("Rare")
                        .price(new BigDecimal("39.99"))
                        .releaseDate(dateFormat.parse("2/20/2024"))
                        .stock(120)
                        .build(),

                BlindBox.builder()
                        .name("Steampunk")
                        .blindBoxCategory(gaming)
                        .brandId(3)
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
