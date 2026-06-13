package com.vetement.lite.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

/**
 * A finalized order created at checkout, persisted in the "orders" collection.
 */
@Document(collection = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    private String id;

    private String userId;

    /** Snapshot of the cart line items at the moment of checkout. */
    private List<CartItem> items;

    private double total;

    private String status;

    private Instant createdAt;
}
