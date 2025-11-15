package com.example.linhkien_store.repository;

import com.example.linhkien_store.entity.Order;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {
  @Query("SELECT o FROM Order o WHERE o.email = ?1 AND o.id = ?2")
  Order findOrderByEmailAndOrderId(String paramString, Long paramLong);
  
  List<Order> findAllByEmail(String paramString);
}
