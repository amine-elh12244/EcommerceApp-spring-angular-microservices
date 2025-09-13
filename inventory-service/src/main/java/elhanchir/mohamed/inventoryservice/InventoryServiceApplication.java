package elhanchir.mohamed.inventoryservice;


import elhanchir.mohamed.inventoryservice.entities.Product;
import elhanchir.mohamed.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.UUID;


@SpringBootApplication

public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            List.of("TV LCD","HP Laptop","Printer HP","Phone Samsung").forEach(
                    name -> {
                        productRepository.save(new Product(UUID.randomUUID().toString(),name,Math.random()*1000, (int) (Math.random()*100)));
                    }
            );

            for (int i = 0; i < 5; i++) {
                productRepository.save(
                        Product.builder()
                                .id("P0"+i)
                                .name("Produit "+i)
                                .price(Math.random()*1000)
                                .quantity((int) (Math.random()*100))
                                .build()
                );
            }
        };
    }

}
