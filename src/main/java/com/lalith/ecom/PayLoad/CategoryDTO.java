package com.lalith.ecom.PayLoad;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.management.MXBean;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class CategoryDTO {
    private Long categoryId;
    private String categoryName;
}
