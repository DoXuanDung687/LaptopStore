package org.example.laptopstore.dto.response.product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDiscountResponse {

    private Long id;
    private String name;
    private String brandName;
    private String imageUrl;
    private String categoryName;
}
