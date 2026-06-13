package com.vetement.lite.payload;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body for PATCH /api/v1/cart/items/{id} — update the quantity of a line item.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateQuantityRequest {

    @Min(1)
    private int quantity;
}
