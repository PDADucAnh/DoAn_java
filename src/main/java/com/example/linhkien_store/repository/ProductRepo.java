package com.example.linhkien_store.repository;

import com.example.linhkien_store.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
  Page<Product> findByProductNameLike(String paramString, Pageable paramPageable);
  
  Page<Product> findByCategoryCategoryId(Long paramLong, Pageable paramPageable);
}
