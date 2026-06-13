package com.vetement.lite.repository;

import com.vetement.lite.model.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends MongoRepository<CartItem, String> {

    List<CartItem> findByUserId(String userId);

    Optional<CartItem> findByUserIdAndProductId(String userId, String productId);

    Optional<CartItem> findByIdAndUserId(String id, String userId);

    void deleteByUserId(String userId);
}
