package com.example.linhkien_store.repository;

import com.example.linhkien_store.entity.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
  @Query("SELECT u FROM User u JOIN FETCH u.addresses a WHERE a.addressId = ?1")
  List<User> findByAddress(Long paramLong);
  
  Optional<User> findByEmail(String paramString);
}
