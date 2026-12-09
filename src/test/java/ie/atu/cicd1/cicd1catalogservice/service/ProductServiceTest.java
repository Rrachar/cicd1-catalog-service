
package ie.atu.cicd1.cicd1catalogservice.service;

import ie.atu.cicd1.cicd1catalogservice.dto.CreateProductRequest;
import ie.atu.cicd1.cicd1catalogservice.model.Category;
import ie.atu.cicd1.cicd1catalogservice.model.Product;
import ie.atu.cicd1.cicd1catalogservice.repository.CategoryRepository;
import ie.atu.cicd1.cicd1catalogservice.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void returnsProductsAboveMinimumPrice() {

        Category category = new Category("Electronics");

        Product laptop = new Product(
                "Laptop", "Gaming laptop", 899.99, category);

        Product keyboard = new Product(
                "Keyboard", "Mechanical keyboard", 79.99, category);

        when(productRepository.findByMinimumPrice(50.0))
                .thenReturn(List.of(laptop, keyboard));

        List<Product> result =
                productService.getByMinimumPrice(50.0);

        assertEquals(2, result.size());
        assertEquals("Laptop", result.get(0).getName());
        assertEquals("Keyboard", result.get(1).getName());

        verify(productRepository).findByMinimumPrice(50.0);
    }

    @Test
    void returnsEmptyListWhenNoProductsQualify() {

        when(productRepository.findByMinimumPrice(5000.0))
                .thenReturn(List.of());

        List<Product> result =
                productService.getByMinimumPrice(5000.0);

        assertTrue(result.isEmpty());

        verify(productRepository).findByMinimumPrice(5000.0);
    }

    @Test
    void createsProductWithExistingCategory() {

        Category category = new Category("Electronics");
        category.setId(1L);

        CreateProductRequest request =
                new CreateProductRequest(
                        "Mouse", "Gaming mouse", 39.99, 1L);

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> {
                    Product product = invocation.getArgument(0);
                    product.setId(10L);
                    return product;
                });

        Product result = productService.createProduct(request);

        assertEquals(10L, result.getId());
        assertEquals("Mouse", result.getName());
        assertEquals("Gaming mouse", result.getDescription());
        assertEquals(39.99, result.getPrice());
        assertEquals(category, result.getCategory());

        verify(categoryRepository).findById(1L);
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void rejectsUnknownCategory() {

        CreateProductRequest request =
                new CreateProductRequest(
                        "Monitor", "Gaming monitor", 199.99, 999L);

        when(categoryRepository.findById(999L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception =
                assertThrows(ResponseStatusException.class,
                        () -> productService.createProduct(request));

        assertEquals(HttpStatus.BAD_REQUEST,
                exception.getStatusCode());

        verify(categoryRepository).findById(999L);

        verify(productRepository, never())
                .save(any(Product.class));
    }
}
