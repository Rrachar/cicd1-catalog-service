package ie.atu.cicd1.cicd1catalogservice.config;

import ie.atu.cicd1.cicd1catalogservice.model.Category;
import ie.atu.cicd1.cicd1catalogservice.model.Product;
import ie.atu.cicd1.cicd1catalogservice.repository.CategoryRepository;
import ie.atu.cicd1.cicd1catalogservice.repository.ProductRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DataInitializer(CategoryRepository categoryRepository,
                           ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {

        if (categoryRepository.count() == 0) {

            Category electronics =
                    categoryRepository.save(new Category("Electronics"));

            Category clothing =
                    categoryRepository.save(new Category("Clothing"));

            productRepository.save(new Product(
                    "Laptop", "Gaming laptop", 899.99, electronics));

            productRepository.save(new Product(
                    "Headphones", "Wireless headphones", 49.99, electronics));

            productRepository.save(new Product(
                    "Keyboard", "Mechanical keyboard", 79.99, electronics));

            productRepository.save(new Product(
                    "Hoodie", "Black hoodie", 29.99, clothing));

            productRepository.save(new Product(
                    "Jacket", "Winter jacket", 89.99, clothing));
        }
    }
}