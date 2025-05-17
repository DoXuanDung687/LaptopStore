package org.example.laptopstore.dto.response.cartitem;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@NoArgsConstructor
public class CartItemResponse {
    private Long id;
    private Long productId;
    private String name;
    private String description;
    private BigDecimal price;
    private String image;
    private Integer quantity;
    public CartItemResponse(Long id, Long productId, String name, String description,
                            BigDecimal price, BigDecimal priceWithColor,
                            String image, int quantity) {
        this.id = id;
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price.add(priceWithColor);
        this.image = image;
        this.quantity = quantity;
    }

}
