package org.example.laptopstore.repository;

import org.example.laptopstore.entity.Product;
import org.example.laptopstore.entity.ProductReview;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductReviewRepository extends JpaRepository<ProductReview, Long> {
    Page<ProductReview> findAllByProduct(Product product , Pageable pageable);
}
