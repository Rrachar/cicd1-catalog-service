package ie.atu.cicd1.cicd1catalogservice.repository;

import ie.atu.cicd1.cicd1catalogservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT p FROM Product p WHERE p.price >= :minPrice")
    List<Product> findByMinimumPrice(@Param("minPrice") double minPrice);

    @Query("SELECT p FROM Product p JOIN p.category c WHERE c.name = :name")
    List<Product> findByCategoryName(@Param("name") String name);
}