package com.example.linhkien_store.service;

import com.example.linhkien_store.entity.Address;
import com.example.linhkien_store.payloads.AddressDTO;
import java.util.List;

public interface AddressService {
  AddressDTO createAddress(AddressDTO paramAddressDTO);
  
  List<AddressDTO> getAddresses();
  
  AddressDTO getAddress(Long paramLong);
  
  AddressDTO updateAddress(Long paramLong, Address paramAddress);
  
  String deleteAddress(Long paramLong);
}
