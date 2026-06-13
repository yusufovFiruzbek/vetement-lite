package com.vetement.lite.payload;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body for POST /api/v1/cart/items — add a product to the cart.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartRequest {

    @NotBlank
    private String productId;

    @Min(1)
    private int quantity;
}
