package com.lalith.ecom.PayLoad;

import com.lalith.ecom.model.User;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class AddressDTO {
    private Long AddressId;
    private String street;
    private String BuildingName;
    private String city;
    private String state;
    private String Country;
    private String pincode;



}
