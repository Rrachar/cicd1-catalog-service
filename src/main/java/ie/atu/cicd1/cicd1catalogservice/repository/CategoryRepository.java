package ie.atu.cicd1.cicd1catalogservice.repository;

import ie.atu.cicd1.cicd1catalogservice.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}