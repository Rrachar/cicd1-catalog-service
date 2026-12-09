package ie.atu.cicd1.cicd1catalogservice.controller;

import ie.atu.cicd1.cicd1catalogservice.dto.CreateProductRequest;
import ie.atu.cicd1.cicd1catalogservice.model.Product;
import ie.atu.cicd1.cicd1catalogservice.service.ProductService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/min-price")
    public List<Product> getByMinimumPrice(
            @RequestParam("price") double price) {
        return productService.getByMinimumPrice(price);
    }

    @GetMapping("/by-category")
    public List<Product> getByCategoryName(
            @RequestParam("name") String name) {
        return productService.getByCategoryName(name);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(
            @RequestBody CreateProductRequest request) {
        return productService.createProduct(request);
    }
}