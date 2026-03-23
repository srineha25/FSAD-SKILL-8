package com.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Laptop", "Electronics", 70000));
            repo.save(new Product("Phone", "Electronics", 30000));
            repo.save(new Product("Shoes", "Fashion", 2000));
            repo.save(new Product("Watch", "Fashion", 5000));
            repo.save(new Product("Table", "Furniture", 10000));
        };
    }
}
