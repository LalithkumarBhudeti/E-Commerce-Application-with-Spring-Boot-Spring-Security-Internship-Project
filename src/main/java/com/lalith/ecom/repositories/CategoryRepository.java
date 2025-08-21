package com.lalith.ecom.repositories;
import com.lalith.ecom.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface CategoryRepository extends JpaRepository<Category,Long>{

    Category findByCategoryName(@NotBlank(message = "Category name cannot be blank") @Size(min = 5, message = "Category name should be min 5 characters") String categoryName);
}
