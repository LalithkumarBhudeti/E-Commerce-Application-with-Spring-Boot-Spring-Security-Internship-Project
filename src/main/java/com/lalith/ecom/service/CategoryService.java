package com.lalith.ecom.service;

import com.lalith.ecom.PayLoad.CategoryDTO;
import com.lalith.ecom.PayLoad.CategoryResponse;


public interface CategoryService {
    //interface is better for loose coupling

    CategoryResponse getAllCategories(Integer pagenumber, Integer pageSize,String sortby,String sortorder);
    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryDTO DeleteCategory(Long categoryId);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
