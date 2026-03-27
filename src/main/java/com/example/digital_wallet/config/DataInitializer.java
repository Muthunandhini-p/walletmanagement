package com.example.digital_wallet.config;

import com.example.digital_wallet.domain.Category;
import com.example.digital_wallet.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initCategories(CategoryRepository categoryRepository) {
        return args -> {
            if (categoryRepository.count() == 0) {
                List<String> categoryNames = Arrays.asList(
                    "Food & Dining",
                    "Transportation",
                    "Utilities & Bills",
                    "Entertainment",
                    "Healthcare",
                    "Shopping",
                    "Education",
                    "Travel",
                    "Personal Care",
                    "Miscellaneous"
                );

                for (String name : categoryNames) {
                    Category category = new Category();
                    category.setName(name);
                    category.setDescription("Default category for " + name);
                    categoryRepository.save(category);
                }
                
                System.out.println("Default categories initialized.");
            }
        };
    }
}
