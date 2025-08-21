package com.lalith.ecom.controller;

import com.lalith.ecom.Config.AppConstants;
import com.lalith.ecom.PayLoad.CategoryDTO;
import com.lalith.ecom.PayLoad.CategoryResponse;


import com.lalith.ecom.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;



    @GetMapping("/categories")
    public ResponseEntity<CategoryResponse> getAllCategories(@RequestParam(name = "pagenumber",defaultValue = AppConstants.PAGE_NUMBER) Integer pagenumber,
                                                             @RequestParam(name = "pagesize",defaultValue = AppConstants.PAGE_SIZE) Integer pagesize,
                                                             @RequestParam(name = "sortby",defaultValue = AppConstants.SORT_CATEGORIES_BY) String sortby,
                                                             @RequestParam(name = "sortorder",defaultValue = AppConstants.SORT_ORDER) String sortorder){
        CategoryResponse categoryResponse = categoryService.getAllCategories(pagenumber,pagesize,sortby,sortorder);
        return new ResponseEntity<>(categoryResponse , HttpStatus.OK);
    }

    @PostMapping("/categories")
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO categoryDTO){
        categoryService.createCategory(categoryDTO);
        return new ResponseEntity<>(categoryDTO, HttpStatus.CREATED);
    }

    @DeleteMapping("/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> DeleteCategory(@Valid @PathVariable Long categoryId){

        CategoryDTO status = categoryService.DeleteCategory(categoryId);
        return new ResponseEntity<>(status, HttpStatus.OK);

    }

    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<CategoryDTO> updateCategory(@Valid @RequestBody CategoryDTO categoryDTO,@PathVariable Long categoryId){

        CategoryDTO savedCategory = categoryService.updateCategory(categoryDTO,categoryId);
        return new ResponseEntity<>(categoryDTO, HttpStatus.OK);

    }


}
