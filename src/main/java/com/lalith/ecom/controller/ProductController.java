package com.lalith.ecom.controller;

import com.lalith.ecom.Config.AppConstants;
import com.lalith.ecom.PayLoad.ProductDTO;
import com.lalith.ecom.PayLoad.ProductResponce;
import com.lalith.ecom.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/admin/categories/{categoryId}/products")
    public ResponseEntity<ProductDTO> addProduct(@Valid @RequestBody ProductDTO productDTO,
                                                 @PathVariable Long categoryId) {
        ProductDTO savedProduct = productService.addProduct(categoryId, productDTO);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    @GetMapping("/public/products")
    public ResponseEntity<ProductResponce> getAllProducts(@RequestParam(name = "pagenumber",defaultValue = AppConstants.PAGE_NUMBER) Integer pagenumber,
                                                          @RequestParam(name = "pagesize",defaultValue = AppConstants.PAGE_SIZE) Integer pagesize,
                                                          @RequestParam(name = "sortby",defaultValue = AppConstants.SORT_PRODUCTS_BY) String sortby,
                                                          @RequestParam(name = "sortorder",defaultValue = AppConstants.SORT_ORDER) String sortorder){
        ProductResponce productResponce = productService.getAllProducts(pagenumber,pagesize,sortby,sortorder);
        return new ResponseEntity<>(productResponce,HttpStatus.OK);
    }

    //get products by category id
    @GetMapping("/public/categories/{categoryId}/products")
    public ResponseEntity<ProductResponce> getProductsByCategory(@PathVariable Long categoryId,
                                                                 @RequestParam(name = "pagenumber",defaultValue = AppConstants.PAGE_NUMBER) Integer pagenumber,
                                                                 @RequestParam(name = "pagesize",defaultValue = AppConstants.PAGE_SIZE) Integer pagesize,
                                                                 @RequestParam(name = "sortby",defaultValue = AppConstants.SORT_PRODUCTS_BY) String sortby,
                                                                 @RequestParam(name = "sortorder",defaultValue = AppConstants.SORT_ORDER) String sortorder){
        ProductResponce productResponce = productService.searchByCategory(categoryId,pagenumber,pagesize,sortby,sortorder);
        return new ResponseEntity<>(productResponce,HttpStatus.OK);
    }

    @GetMapping("/public/products/keyword/{keyword}")
    public ResponseEntity<ProductResponce> getProductByKeyword(@PathVariable String keyword,
                                                               @RequestParam(name = "pagenumber",defaultValue = AppConstants.PAGE_NUMBER) Integer pagenumber,
                                                               @RequestParam(name = "pagesize",defaultValue = AppConstants.PAGE_SIZE) Integer pagesize,
                                                               @RequestParam(name = "sortby",defaultValue = AppConstants.SORT_PRODUCTS_BY) String sortby,
                                                               @RequestParam(name = "sortorder",defaultValue = AppConstants.SORT_ORDER) String sortorder){
        ProductResponce productResponce =productService.searchBykeyword(keyword,pagenumber,pagesize,sortby,sortorder);
        return new ResponseEntity<>(productResponce,HttpStatus.OK);
    }

    @PutMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDTO> updateProduct(@Valid @RequestBody ProductDTO productDTO,@PathVariable Long productId){
        ProductDTO savedProduct = productService.updateProduct(productDTO,productId);
        return new ResponseEntity<>(savedProduct,HttpStatus.OK);
    }
    @DeleteMapping("/admin/products/{productId}")
    public ResponseEntity<ProductDTO> DeleteProduct(@PathVariable Long productId){
        ProductDTO status = productService.DeleteProduct(productId);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }

    @PutMapping("products/{productId}/Image")
    public ResponseEntity<ProductDTO> updateProductImage(@PathVariable Long productId,@RequestParam("Image") MultipartFile Image) throws IOException {
        ProductDTO updatedProductImage = productService.UpdateProductImage(productId,Image);
        return new ResponseEntity<>(updatedProductImage,HttpStatus.OK);

    }
}