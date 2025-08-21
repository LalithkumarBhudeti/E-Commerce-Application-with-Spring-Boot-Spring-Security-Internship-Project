package com.lalith.ecom.service;

import com.lalith.ecom.PayLoad.AddressDTO;
import com.lalith.ecom.model.User;
import jakarta.validation.Valid;

import java.util.List;

public interface AddressService {

    AddressDTO createAdresses(AddressDTO address, User user);

    List<AddressDTO> getAddresses();

    AddressDTO getAddressById(Long addressId);

    List<AddressDTO> getUserAddress(User user);

    AddressDTO updateAddress(@Valid Long addressId, AddressDTO addressDTO);

    String deleteAddress(Long addressId);
}
