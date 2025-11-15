package com.example.linhkien_store.repository;

import com.example.linhkien_store.entity.CartItem;
import com.example.linhkien_store.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface CartItemRepo extends JpaRepository<CartItem, Long> {
  @Query("SELECT ci.product FROM CartItem ci WHERE ci.product.id = ?1")
  Product findProductById(Long paramLong);
  
  @Query("SELECT ci FROM CartItem ci WHERE ci.cart.id = ?1 AND ci.product.id = ?2")
  CartItem findCartItemByProductIdAndCartId(Long paramLong1, Long paramLong2);
  
  @Modifying
  @Query("DELETE FROM CartItem ci WHERE ci.cart.id = ?1 AND ci.product.id = ?2")
  void deleteCartItemByProductIdAndCartId(Long paramLong1, Long paramLong2);
}
