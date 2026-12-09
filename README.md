# Lab 9 – Mockito and MockMvc

## Reflection Questions

### 1. What is the difference between @Mock and @MockitoBean?

`@Mock` creates a mock object using Mockito without loading the Spring application context. It is used in unit tests to isolate the class being tested.

`@MockitoBean` creates a mock object within the Spring application context, replacing the real bean. This allows us to test the controller without using the actual service implementation.

### 2. Why does ProductServiceTest mock two repositories?

ProductService depends on both ProductRepository and CategoryRepository. Mocking both repositories allows us to test the service logic independently without connecting to a real database.

ProductRepository is used to retrieve and save products, while CategoryRepository is used to check whether a category exists.

### 3. Why is checking HTTP 200 alone not enough when testing the minimum-price endpoint?

HTTP 200 only confirms that the request was successful. It does not confirm that the correct products were returned.

We also need to check the JSON response to verify that the returned products contain the expected names, prices and other relevant information.

### 4. Why does the unknown category test verify that save() is never called?

If the category does not exist, the product should not be saved to the database.

Using `verify(productRepository, never()).save(any(Product.class))` confirms that the service rejects the invalid request and prevents an invalid product from being stored.

### 5. Would these tests detect an incorrect JPQL JOIN in ProductRepository?

No the repositories are mocked in the unit tests, meaning the actual JPQL queries are not executed.

A repository integration test using `@DataJpaTest` and a test database would be needed to verify that the JPQL JOIN works correctly.