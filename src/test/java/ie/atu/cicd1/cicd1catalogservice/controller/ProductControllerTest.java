
package ie.atu.cicd1.cicd1catalogservice.controller;

import ie.atu.cicd1.cicd1catalogservice.dto.CreateProductRequest;
import ie.atu.cicd1.cicd1catalogservice.model.Category;
import ie.atu.cicd1.cicd1catalogservice.model.Product;
import ie.atu.cicd1.cicd1catalogservice.service.ProductService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    void returnsProductsAsJson() throws Exception {

        Category category = new Category("Electronics");
        category.setId(1L);

        Product product = new Product(
                "Laptop", "Gaming laptop", 899.99, category);

        product.setId(1L);

        when(productService.getByMinimumPrice(50.0))
                .thenReturn(List.of(product));

        mockMvc.perform(get("/products/min-price")
                        .param("price", "50"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Laptop"))
                .andExpect(jsonPath("$[0].price").value(899.99));

        verify(productService).getByMinimumPrice(50.0);
    }

    @Test
    void missingPriceReturnsBadRequest() throws Exception {

        mockMvc.perform(get("/products/min-price"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(productService);
    }

    @Test
    void returnsProductsByCategory() throws Exception {

        Category category = new Category("Electronics");
        category.setId(1L);

        Product product = new Product(
                "Keyboard", "Mechanical keyboard",
                79.99, category);

        product.setId(2L);

        when(productService.getByCategoryName("Electronics"))
                .thenReturn(List.of(product));

        mockMvc.perform(get("/products/by-category")
                        .param("name", "Electronics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Keyboard"))
                .andExpect(jsonPath("$[0].category.name")
                        .value("Electronics"));

        verify(productService).getByCategoryName("Electronics");
    }

    @Test
    void createsProductReturnsCreated() throws Exception {

        Category category = new Category("Electronics");
        category.setId(1L);

        Product product = new Product(
                "Mouse", "Gaming mouse", 39.99, category);

        product.setId(10L);

        when(productService.createProduct(
                any(CreateProductRequest.class)))
                .thenReturn(product);

        String requestBody = """
                {
                    "name": "Mouse",
                    "description": "Gaming mouse",
                    "price": 39.99,
                    "categoryId": 1
                }
                """;

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.name").value("Mouse"))
                .andExpect(jsonPath("$.price").value(39.99))
                .andExpect(jsonPath("$.category.id").value(1));

        verify(productService).createProduct(
                argThat(request ->
                        "Mouse".equals(request.getName())
                                && "Gaming mouse".equals(request.getDescription())
                                && request.getPrice() == 39.99
                                && Long.valueOf(1L).equals(request.getCategoryId())));
    }
}
