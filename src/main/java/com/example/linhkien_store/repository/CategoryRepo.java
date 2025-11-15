package com.example.linhkien_store.repository;

import com.example.linhkien_store.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepo extends JpaRepository<Category, Long> {
  Category findByCategoryName(String paramString);
}
