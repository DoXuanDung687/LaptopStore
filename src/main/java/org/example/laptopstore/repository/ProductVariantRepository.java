package org.example.laptopstore.repository;

import org.example.laptopstore.entity.ProductOption;
import org.example.laptopstore.entity.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductVariantRepository extends JpaRepository<ProductVariant, Long> {

    @Modifying
    @Query("UPDATE ProductVariant pv SET pv.isDelete = true WHERE pv.option.product.id = :productId")
    void updateDeleteProductVariantByProductId(Long productId);

    @Modifying
    @Query("UPDATE ProductVariant pv SET pv.isDelete = true WHERE pv.option.product.category.id = :categoryId")
    void updateDeleteProductVariantByCategoryId(Long categoryId);

    @Modifying
    @Query("UPDATE ProductVariant pv SET pv.isDelete = true WHERE pv.option.product.brand.id = :brandId")
    void updateDeleteProductVariantByBrandId(Long brandId);
}
