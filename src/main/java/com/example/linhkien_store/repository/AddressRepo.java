package com.example.linhkien_store.repository;

import com.example.linhkien_store.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address, Long> {
  Address findByCountryAndStateAndCityAndPincodeAndStreetAndBuildingName(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6);
}
