package org.example.laptopstore.repository;

import org.example.laptopstore.entity.User;
import org.example.laptopstore.entity.Withdrawal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WithdrawalRepository extends JpaRepository<Withdrawal, Long> {

    Page<Withdrawal> findAllByUser(User user, Pageable pageable);
}
