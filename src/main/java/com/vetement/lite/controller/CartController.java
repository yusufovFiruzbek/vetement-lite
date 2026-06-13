package com.vetement.lite.controller;

import com.vetement.lite.model.CartItem;
import com.vetement.lite.model.Order;
import com.vetement.lite.payload.CartRequest;
import com.vetement.lite.payload.UpdateQuantityRequest;
import com.vetement.lite.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Authenticated shopping-cart endpoints. The cart lives in MongoDB; the
 * current user is resolved from the JWT (authentication.getName() == email).
 */
@RestController
@RequestMapping("/api/v1/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public List<CartItem> getCart(Authentication authentication) {
        return cartService.getCart(authentication.getName());
    }

    @PostMapping("/items")
    public ResponseEntity<CartItem> addItem(Authentication authentication,
                                            @Valid @RequestBody CartRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cartService.addItem(authentication.getName(), request));
    }

    @PatchMapping("/items/{id}")
    public CartItem updateQuantity(Authentication authentication,
                                   @PathVariable String id,
                                   @Valid @RequestBody UpdateQuantityRequest request) {
        return cartService.updateQuantity(authentication.getName(), id, request.getQuantity());
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> removeItem(Authentication authentication, @PathVariable String id) {
        cartService.removeItem(authentication.getName(), id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/checkout")
    public Order checkout(Authentication authentication) {
        return cartService.checkout(authentication.getName());
    }
}
