package org.sid.inventoryservice;

import org.sid.inventoryservice.entities.Product;
import org.sid.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ProductRepository productRepository) {
        return args -> {

            List.of("computer", "phone", "printer").forEach(name -> {
                Product product = Product.builder()
                        .name(name)
                        .price(100 + Math.random() * 900)
                        .quantity((int) (Math.random() * 100))
                        .build();
                productRepository.save(product);
            });

        };
    }
}
