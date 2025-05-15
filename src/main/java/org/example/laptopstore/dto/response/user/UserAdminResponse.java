package org.example.laptopstore.dto.response.user;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Data
public class UserAdminResponse {
    private Long id;
    private String fullName;
    private String username;
    private String email;
    private Integer gender;
    private LocalDate dateOfBirth;
    private Instant createdAt;
    private Instant updatedAt;
    private BigDecimal balance;
    private LocalDate vipExpiry;
    private Boolean isBlocked;
}
