package com.vetement.lite.service;

import com.vetement.lite.model.CartItem;
import com.vetement.lite.model.Order;
import com.vetement.lite.model.Product;
import com.vetement.lite.model.User;
import com.vetement.lite.payload.CartRequest;
import com.vetement.lite.repository.CartItemRepository;
import com.vetement.lite.repository.OrderRepository;
import com.vetement.lite.repository.ProductRepository;
import com.vetement.lite.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

/**
 * Shopping-cart logic. The cart is persisted entirely in MongoDB — there is no
 * client-side cart state. All reads/writes operate on the authenticated user's
 * documents, resolved from the JWT subject (email).
 */
@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public List<CartItem> getCart(String email) {
        return cartItemRepository.findByUserId(currentUserId(email));
    }

    public CartItem addItem(String email, CartRequest request) {
        String userId = currentUserId(email);
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Product not found: " + request.getProductId()));

        // If the product is already in the cart, increment its quantity (upsert behaviour).
        CartItem item = cartItemRepository.findByUserIdAndProductId(userId, product.getId())
                .orElse(CartItem.builder()
                        .userId(userId)
                        .productId(product.getId())
                        .quantity(0)
                        .build());

        item.setProductName(product.getName());
        item.setImageUrl(product.getImageUrl());
        item.setPrice(product.getPrice());
        item.setQuantity(item.getQuantity() + request.getQuantity());

        return cartItemRepository.save(item);
    }

    public CartItem updateQuantity(String email, String itemId, int quantity) {
        String userId = currentUserId(email);
        if (quantity < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be at least 1");
        }
        CartItem item = cartItemRepository.findByIdAndUserId(itemId, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart item not found: " + itemId));
        item.setQuantity(quantity);
        return cartItemRepository.save(item);
    }

    public void removeItem(String email, String itemId) {
        String userId = currentUserId(email);
        CartItem item = cartItemRepository.findByIdAndUserId(itemId, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart item not found: " + itemId));
        cartItemRepository.delete(item);
    }

    public Order checkout(String email) {
        String userId = currentUserId(email);
        List<CartItem> items = cartItemRepository.findByUserId(userId);
        if (items.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cart is empty");
        }

        double total = items.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        Order order = Order.builder()
                .userId(userId)
                .items(items)
                .total(Math.round(total * 100.0) / 100.0)
                .status("CONFIRMED")
                .createdAt(Instant.now())
                .build();

        Order saved = orderRepository.save(order);

        // Clear the persisted cart once the order is created.
        cartItemRepository.deleteByUserId(userId);

        return saved;
    }

    private String currentUserId(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unknown user"));
        return user.getId();
    }
}
