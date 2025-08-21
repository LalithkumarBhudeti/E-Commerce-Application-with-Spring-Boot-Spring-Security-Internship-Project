package com.lalith.ecom.controller;

import com.lalith.ecom.PayLoad.AddressDTO;
import com.lalith.ecom.Util.AuthUtil;
import com.lalith.ecom.model.User;
import com.lalith.ecom.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AddressController {

    @Autowired
    private AuthUtil authUtil;

    @Autowired
    private AddressService addressService;

    @PostMapping("/api/admin/addresses")
    public ResponseEntity<AddressDTO> CreateAdresses(@Valid @RequestBody AddressDTO address){
        User user = authUtil.loggedInUser();
        AddressDTO savedProduct = addressService.createAdresses(address, user);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }
    @GetMapping("/addresses")
    public ResponseEntity<List<AddressDTO>> getAddresses(){
        List<AddressDTO> addressList = addressService.getAddresses();
        return new ResponseEntity<>(addressList, HttpStatus.OK);
    }

    @GetMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDTO> getAddressById(@PathVariable Long addressId){
        AddressDTO addressDTO = addressService.getAddressById(addressId);
        return new ResponseEntity<>(addressDTO, HttpStatus.OK);
    }
    @GetMapping("/user/addresses")
    public ResponseEntity<List<AddressDTO>> getAddressesByUserId(){
        User user = authUtil.loggedInUser();
        List<AddressDTO> addressList = addressService.getUserAddress(user);
        return new ResponseEntity<>(addressList, HttpStatus.OK);
    }

    @PutMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDTO> updateAddress(@Valid @PathVariable Long addressId,@RequestBody AddressDTO addressDTO){
        AddressDTO savedAddress = addressService.updateAddress(addressId,addressDTO);
        return new ResponseEntity<>(savedAddress, HttpStatus.OK);
    }

    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<String> deleteAddress(@PathVariable Long addressId){
        String status = addressService.deleteAddress(addressId);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }


}
