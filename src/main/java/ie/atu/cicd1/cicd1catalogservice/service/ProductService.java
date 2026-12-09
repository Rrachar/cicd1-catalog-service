package ie.atu.cicd1.cicd1catalogservice.service;

import ie.atu.cicd1.cicd1catalogservice.dto.CreateProductRequest;
import ie.atu.cicd1.cicd1catalogservice.model.Category;
import ie.atu.cicd1.cicd1catalogservice.model.Product;
import ie.atu.cicd1.cicd1catalogservice.repository.CategoryRepository;
import ie.atu.cicd1.cicd1catalogservice.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getByMinimumPrice(double minPrice) {
        return productRepository.findByMinimumPrice(minPrice);
    }

    public List<Product> getByCategoryName(String name) {
        return productRepository.findByCategoryName(name);
    }

    public Product createProduct(CreateProductRequest request) {

        Category category = categoryRepository
                .findById(request.getCategoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Category not found"));

        Product product = new Product(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                category
        );

        return productRepository.save(product);
    }
}