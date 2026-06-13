package com.vetement.lite.config;

import com.vetement.lite.model.Product;
import com.vetement.lite.model.Role;
import com.vetement.lite.model.User;
import com.vetement.lite.repository.ProductRepository;
import com.vetement.lite.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeds a default admin, a default user, and a few products on first run so the
 * application is genuinely ready-to-run against an empty database.
 *
 *   admin@vetement.com / admin123  (ADMIN)
 *   user@vetement.com  / user123   (USER)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(User.builder()
                    .name("Store Admin")
                    .email("admin@vetement.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build());
            userRepository.save(User.builder()
                    .name("Demo Shopper")
                    .email("user@vetement.com")
                    .password(passwordEncoder.encode("user123"))
                    .role(Role.USER)
                    .build());
            log.info("Seeded default users (admin@vetement.com / user@vetement.com).");
        }

        if (productRepository.count() == 0) {
            productRepository.saveAll(List.of(
                    Product.builder().name("Minimal Wool Coat").description("Tailored charcoal wool overcoat.")
                            .price(189.00).stock(12).category("Outerwear")
                            .imageUrl("https://images.unsplash.com/photo-1539533018447-63fcce2678e3?w=600&q=80").build(),
                    Product.builder().name("Linen Oversized Shirt").description("Breathable off-white linen shirt.")
                            .price(59.00).stock(40).category("Shirts")
                            .imageUrl("https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf?w=600&q=80").build(),
                    Product.builder().name("Slim Tapered Trousers").description("Stretch cotton trousers in slate.")
                            .price(79.00).stock(25).category("Bottoms")
                            .imageUrl("https://images.unsplash.com/photo-1473966968600-fa801b869a1a?w=600&q=80").build(),
                    Product.builder().name("Knit Merino Sweater").description("Lightweight emerald merino knit.")
                            .price(95.00).stock(18).category("Knitwear")
                            .imageUrl("https://images.unsplash.com/photo-1610652492500-ded49ceeb378?w=600&q=80").build()
            ));
            log.info("Seeded default product catalog.");
        }
    }
}
