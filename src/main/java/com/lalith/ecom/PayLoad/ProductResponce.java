package com.lalith.ecom.PayLoad;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponce {
    private List<ProductDTO> content;

    private Integer pagenumber;
    private Integer pagesize;
    private Long totalElements;
    private Long totalPages;
    private Boolean lastpage;
}
