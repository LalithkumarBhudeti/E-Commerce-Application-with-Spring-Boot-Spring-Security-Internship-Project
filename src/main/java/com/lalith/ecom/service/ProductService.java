package com.lalith.ecom.service;

import com.lalith.ecom.PayLoad.ProductDTO;
import com.lalith.ecom.PayLoad.ProductResponce;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductService {
    ProductDTO UpdateProductImage(Long productId, MultipartFile image) throws IOException;

    ProductDTO addProduct(Long categoryId, ProductDTO product);

    ProductResponce getAllProducts(Integer pagenumber, Integer pagesize, String sortby, String sortorder);
    ProductResponce searchByCategory(Long categoryId, Integer pagenumber, Integer pagesize, String sortby, String sortorder);

    ProductResponce searchBykeyword(String keyword, Integer pagenumber, Integer pagesize, String sortby, String sortorder);

    ProductDTO updateProduct(ProductDTO product, Long productId);

    ProductDTO DeleteProduct(Long productId);
}
