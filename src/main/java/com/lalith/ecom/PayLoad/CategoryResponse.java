package com.lalith.ecom.PayLoad;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@NoArgsConstructor
@AllArgsConstructor

public class CategoryResponse {
    private List<CategoryDTO> content;
    private Integer pagenumber;
    private Integer pagesize;
    private Long totalElements;
    private Long totalPages;
    private Boolean lastpage;
}
