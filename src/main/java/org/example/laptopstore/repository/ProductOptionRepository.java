package org.example.laptopstore.repository;

import org.example.laptopstore.entity.Product;
import org.example.laptopstore.entity.ProductOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductOptionRepository extends JpaRepository<ProductOption, Long> {

    Optional<ProductOption> findByIdAndIsDeleteFalse(Long id);

    @Modifying
    @Query("UPDATE ProductOption po SET po.isDelete = true WHERE po.product.category.id = :categoryId")
    void updateDeleteProductOptionByCategoryId(Long categoryId);

    @Modifying
    @Query("UPDATE ProductOption po SET po.isDelete = true WHERE po.product.id = :productId")
    void updateDeleteProductOptionByProductId(Long productId);

    @Modifying
    @Query("UPDATE ProductOption po SET po.isDelete = true WHERE po.product.brand.id = :brandId")
    void updateDeleteProductOptionByBrandId(Long brandId);
}
