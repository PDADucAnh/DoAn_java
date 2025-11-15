package com.example.linhkien_store.controller;

import com.example.linhkien_store.entity.Address;
import com.example.linhkien_store.payloads.AddressDTO;
import com.example.linhkien_store.service.AddressService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/admin"})
@SecurityRequirement(name = "E-Commerce Application")
@CrossOrigin(origins = {"*"})
public class AddressController {
  @Autowired
  private AddressService addressService;
  
  @PostMapping({"/address"})
  public ResponseEntity<AddressDTO> createAddress(@Valid @RequestBody AddressDTO addressDTO) {
    AddressDTO savedAddressDTO = this.addressService.createAddress(addressDTO);
    return new ResponseEntity(savedAddressDTO, (HttpStatusCode)HttpStatus.CREATED);
  }
  
  @GetMapping({"/addresses"})
  public ResponseEntity<List<AddressDTO>> getAddresses() {
    List<AddressDTO> addressDTOs = this.addressService.getAddresses();
    return new ResponseEntity(addressDTOs, (HttpStatusCode)HttpStatus.FOUND);
  }
  
  @GetMapping({"/addresses/{addressId}"})
  public ResponseEntity<AddressDTO> getAddress(@PathVariable Long addressId) {
    AddressDTO addressDTO = this.addressService.getAddress(addressId);
    return new ResponseEntity(addressDTO, (HttpStatusCode)HttpStatus.FOUND);
  }
  
  @PutMapping({"/addresses/{addressId}"})
  public ResponseEntity<AddressDTO> updateAddress(@PathVariable Long addressId, @RequestBody Address address) {
    AddressDTO addressDTO = this.addressService.updateAddress(addressId, address);
    return new ResponseEntity(addressDTO, (HttpStatusCode)HttpStatus.OK);
  }
  
  @DeleteMapping({"/addresses/{addressId}"})
  public ResponseEntity<String> deleteAddress(@PathVariable Long addressId) {
    String status = this.addressService.deleteAddress(addressId);
    return new ResponseEntity(status, (HttpStatusCode)HttpStatus.OK);
  }
}
