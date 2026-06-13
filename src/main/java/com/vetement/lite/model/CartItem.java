package com.vetement.lite.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * A single line item in a user's cart, persisted in the "cart_items" collection.
 * The cart is server-side state only — the front-end never keeps cart state locally.
 */
@Document(collection = "cart_items")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    @Id
    private String id;

    /** Owning user id (MongoDB User._id). */
    private String userId;

    private String productId;

    private String productName;

    private String imageUrl;

    private double price;

    private int quantity;
}
