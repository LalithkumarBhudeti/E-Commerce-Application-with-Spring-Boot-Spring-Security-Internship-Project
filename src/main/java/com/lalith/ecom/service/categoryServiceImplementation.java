package com.lalith.ecom.service;

import com.lalith.ecom.PayLoad.CategoryDTO;
import com.lalith.ecom.PayLoad.CategoryResponse;
import com.lalith.ecom.exceptions.APIException;
import com.lalith.ecom.exceptions.ResourceNotFoundException;
import com.lalith.ecom.model.Category;
import com.lalith.ecom.repositories.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class categoryServiceImplementation implements CategoryService{
    @Autowired
    private ModelMapper modelmapper;
    @Autowired
    private CategoryRepository categoryRepository;


    @Override
    public CategoryResponse getAllCategories(Integer pagenumber, Integer pageSize, String sortby, String sortorder) {
        Sort sortbyandorder = sortorder.equalsIgnoreCase("asc") ? Sort.by(sortby).ascending() : Sort.by(sortby).descending();
        //Sort sortby1 = sortby.equalsIgnoreCase("categoryName") ? sortbyandorder : Sort.by("categoryId").ascending();

        Pageable pagedetails = PageRequest.of(pagenumber, pageSize, sortbyandorder);
        Page<Category> categoryPage = categoryRepository.findAll(pagedetails);
        List<Category> savedCategory = categoryPage.getContent();
        if(savedCategory.isEmpty()) {
            throw new APIException("Category is empty");
        }
        List<CategoryDTO> categoryDTOS = savedCategory.stream().map(category -> modelmapper.map(category, CategoryDTO.class)).toList();
        CategoryResponse categoryResponce = new CategoryResponse();
        categoryResponce.setContent(categoryDTOS);
        categoryResponce.setPagenumber(categoryPage.getNumber());
        categoryResponce.setPagesize(categoryPage.getSize());
        categoryResponce.setTotalElements(categoryPage.getTotalElements());
        categoryResponce.setTotalPages((long) categoryPage.getTotalPages());
        categoryResponce.setLastpage(categoryPage.isLast());

        return categoryResponce;
    }
    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = modelmapper.map(categoryDTO, Category.class);
        Category CategoryFromDb = categoryRepository.findByCategoryName(category.getCategoryName());
        if(CategoryFromDb != null) {
            throw new APIException(category.getCategoryName()+"Category already exists");
        }
        Category savedCategory =  categoryRepository.save(category);
        return modelmapper.map(savedCategory, CategoryDTO.class);
    }


    @Override
    public CategoryDTO DeleteCategory(Long categoryId) {
        Category existingCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryid", categoryId));

        categoryRepository.delete(existingCategory);
        return modelmapper.map(existingCategory, CategoryDTO.class);



    }

    @Override
    public CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId) {
        Category savedCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryid", categoryId));
        Category category = modelmapper.map(categoryDTO, Category.class);
        category.setCategoryId(categoryId);
        savedCategory = categoryRepository.save(category);
        return modelmapper.map(savedCategory, CategoryDTO.class);
    }

}
