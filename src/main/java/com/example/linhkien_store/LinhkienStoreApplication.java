package com.example.linhkien_store;

import com.example.linhkien_store.config.AppConstants;
import com.example.linhkien_store.entity.Role;
import com.example.linhkien_store.repository.RoleRepo;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import java.util.List;
import java.util.Objects;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@SecurityScheme(name = "E-Commerce Application", scheme = "bearer", type = SecuritySchemeType.HTTP, in = SecuritySchemeIn.HEADER)
public class LinhkienStoreApplication implements CommandLineRunner {
  @Autowired
  private RoleRepo roleRepo;
  
  public static void main(String[] args) {
    SpringApplication.run(com.example.linhkien_store.LinhkienStoreApplication.class, args);
  }
  
  @Bean
  public ModelMapper modelMapper() {
    return new ModelMapper();
  }
  
  public void run(String... args) throws Exception {
    try {
      Role adminRole = new Role();
      adminRole.setRoleId(AppConstants.ADMIN_ID);
      adminRole.setRoleName("ADMIN");
      Role userRole = new Role();
      userRole.setRoleId(AppConstants.USER_ID);
      userRole.setRoleName("USER");
      List<Role> roles = List.of(adminRole, userRole);
      List<Role> savedRoles = this.roleRepo.saveAll(roles);
      Objects.requireNonNull(System.out);
      savedRoles.forEach(System.out::println);
    } catch (Exception e) {
      e.printStackTrace();
    } 
  }
}
