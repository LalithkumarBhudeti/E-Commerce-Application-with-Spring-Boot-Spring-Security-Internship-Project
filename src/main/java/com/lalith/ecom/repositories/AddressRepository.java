package com.lalith.ecom.repositories;

import com.lalith.ecom.PayLoad.AddressDTO;
import com.lalith.ecom.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Long> {
}
