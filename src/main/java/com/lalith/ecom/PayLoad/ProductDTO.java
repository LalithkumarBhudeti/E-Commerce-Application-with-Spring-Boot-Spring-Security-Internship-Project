package com.lalith.ecom.PayLoad;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ProductDTO {
    private Long productId;
    private String productName;
    private String image;
    private String Description;
    private Integer Quantity;
    private Double price;
    private Double discount;
    private Double specialPrice;
    //private String categoryName;
}
