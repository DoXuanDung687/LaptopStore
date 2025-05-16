package org.example.laptopstore.repository;

import org.example.laptopstore.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByIdAndIsDeleteFalse(Long id);

    @Modifying
    @Query("UPDATE Product p SET p.isDelete = true WHERE p.brand.id = :brandId")
    void updateDeleteProductByBrandId(Long brandId);
    @Modifying
    @Query("UPDATE Product p SET p.isDelete = true WHERE p.category.id = :categoryId")
    void updateDeleteProductByCategoryId(Long categoryId);
}
