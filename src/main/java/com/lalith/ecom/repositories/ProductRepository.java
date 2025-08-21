package com.lalith.ecom.repositories;

import com.lalith.ecom.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    Page<Product> findByCategory_CategoryIdOrderByPriceAsc(Long categoryId, Pageable pagedetails);

    Page<Product> findByProductNameContainingIgnoreCase(String keyword, Pageable pagedetails);
}
