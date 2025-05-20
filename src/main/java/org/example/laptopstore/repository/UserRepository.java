package org.example.laptopstore.repository;

import org.example.laptopstore.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    User findByEmail(String email);
    @Query("SELECT u FROM User u WHERE " +
            "(LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(u.fullName) LIKE LOWER(CONCAT('%', :keyword, '%')))" +
            "AND u.role.name <> 'ADMIN' ORDER BY u.createdAt DESC"
    )
    Page<User> findAllByKeyword(String keyword, Pageable pageable);

    @Query("Select u.balance from User u where u.id = :userId ")
    BigDecimal findBalanceByUserId(@Param("userId") Long userId);
}
