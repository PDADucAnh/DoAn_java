package com.example.linhkien_store.service.impl;

import com.example.linhkien_store.entity.Address;
import com.example.linhkien_store.entity.User;
import com.example.linhkien_store.exceptions.APIException;
import com.example.linhkien_store.exceptions.ResourceNotFoundException;
import com.example.linhkien_store.payloads.AddressDTO;
import com.example.linhkien_store.repository.AddressRepo;
import com.example.linhkien_store.repository.UserRepo;
import com.example.linhkien_store.service.AddressService;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Transactional
@Service
public class AddressServiceImpl implements AddressService {
  @Autowired
  private AddressRepo addressRepo;
  
  @Autowired
  private UserRepo userRepo;
  
  @Autowired
  private ModelMapper modelMapper;
  
  public AddressDTO createAddress(AddressDTO addressDTO) {
    String country = addressDTO.getCountry();
    String state = addressDTO.getState();
    String city = addressDTO.getCity();
    String pincode = addressDTO.getPincode();
    String street = addressDTO.getStreet();
    String buildingName = addressDTO.getBuildingName();
    Address addressFromDB = this.addressRepo.findByCountryAndStateAndCityAndPincodeAndStreetAndBuildingName(country, state, city, pincode, street, buildingName);
    if (addressFromDB != null)
      throw new APIException("Address already exists with addressId: " + addressFromDB.getAddressId()); 
    Address address = (Address)this.modelMapper.map(addressDTO, Address.class);
    Address savedAddress = (Address)this.addressRepo.save(address);
    return (AddressDTO)this.modelMapper.map(savedAddress, AddressDTO.class);
  }
  
  public List<AddressDTO> getAddresses() {
    List<Address> addresses = this.addressRepo.findAll();
    List<AddressDTO> addressDTOs = (List<AddressDTO>)addresses.stream().map(address -> (AddressDTO)this.modelMapper.map(address, AddressDTO.class)).collect(Collectors.toList());
    return addressDTOs;
  }
  
  public AddressDTO getAddress(Long addressId) {
    Address address = (Address)this.addressRepo.findById(addressId).orElseThrow(() -> new ResourceNotFoundException("Address", "addressId", addressId));
    return (AddressDTO)this.modelMapper.map(address, AddressDTO.class);
  }
  
  public AddressDTO updateAddress(Long addressId, Address address) {
    Address addressFromDB = this.addressRepo.findByCountryAndStateAndCityAndPincodeAndStreetAndBuildingName(address
        .getCountry(), address.getState(), address.getCity(), address.getPincode(), address.getStreet(), address
        .getBuildingName());
    if (addressFromDB == null) {
      addressFromDB = (Address)this.addressRepo.findById(addressId).orElseThrow(() -> new ResourceNotFoundException("Address", "addressId", addressId));
      addressFromDB.setCountry(address.getCountry());
      addressFromDB.setState(address.getState());
      addressFromDB.setCity(address.getCity());
      addressFromDB.setPincode(address.getPincode());
      addressFromDB.setStreet(address.getStreet());
      addressFromDB.setBuildingName(address.getBuildingName());
      Address updatedAddress = (Address)this.addressRepo.save(addressFromDB);
      return (AddressDTO)this.modelMapper.map(updatedAddress, AddressDTO.class);
    } 
    List<User> users = this.userRepo.findByAddress(addressId);
    Address a = addressFromDB;
    users.forEach(user -> user.getAddresses().add(a));
    deleteAddress(addressId);
    return (AddressDTO)this.modelMapper.map(addressFromDB, AddressDTO.class);
  }
  
  public String deleteAddress(Long addressId) {
    Address addressFromDB = (Address)this.addressRepo.findById(addressId).orElseThrow(() -> new ResourceNotFoundException("Address", "addressId", addressId));
    List<User> users = this.userRepo.findByAddress(addressId);
    users.forEach(user -> {
          user.getAddresses().remove(addressFromDB);
          this.userRepo.save(user);
        });
    this.addressRepo.deleteById(addressId);
    return "Address deleted succesfully with addressId: " + addressId;
  }
}
