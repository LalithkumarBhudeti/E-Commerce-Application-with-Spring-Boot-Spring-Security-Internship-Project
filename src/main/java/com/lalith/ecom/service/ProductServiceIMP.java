package com.lalith.ecom.service;

import com.lalith.ecom.PayLoad.CartDTO;
import com.lalith.ecom.PayLoad.ProductDTO;
import com.lalith.ecom.PayLoad.ProductResponce;
import com.lalith.ecom.exceptions.APIException;
import com.lalith.ecom.exceptions.ResourceNotFoundException;
import com.lalith.ecom.model.Cart;
import com.lalith.ecom.model.Category;
import com.lalith.ecom.model.Product;
import com.lalith.ecom.repositories.CartRepository;
import com.lalith.ecom.repositories.CategoryRepository;
import com.lalith.ecom.repositories.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;

import static java.util.stream.Collectors.toList;
import org.springframework.data.domain.Page;

@Service
public class ProductServiceIMP implements ProductService{


    private  ProductRepository productRepository;
    private  CategoryRepository categoryRepository;
    private ModelMapper modelMapper;
    private FileService fileService;

    @Value("${project.image}")
    private String path;

//    @Value("${project.image:defaultValue}")
//    private String projectImage;
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private CartService cartService;

    @Autowired
    public ProductServiceIMP(ProductRepository productRepository,
                             CategoryRepository categoryRepository,
                             ModelMapper modelMapper,FileService fileService) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
        this.fileService = fileService;
    }

    @Override
    public ProductDTO addProduct(Long categoryId, ProductDTO productDTO) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));

        boolean ifProductNotPresent =  true;
        List<Product>  products = category.getProducts();
        for (Product value : products) {
            if (value.getProductName().equalsIgnoreCase(productDTO.getProductName())) {
                ifProductNotPresent = false;
                break;
            }
        }
        if(ifProductNotPresent){
            Product product = modelMapper.map(productDTO, Product.class);
            product.setImage("default.png");
            product.setCategory(category);
            double specialprice =  product.getPrice() - (product.getDiscount() * 0.01)*(product.getPrice());
            product.setSpecialPrice(specialprice);
            Product savedProduct = productRepository.save(product);
            return modelMapper.map(savedProduct, ProductDTO.class);
        }
        else{
            throw new APIException("Product already exist");
        }

    }

    @Override
    public ProductResponce getAllProducts(Integer pagenumber, Integer pageSize, String sortby, String sortorder) {
        Sort sortbyandorder = sortorder.equalsIgnoreCase("asc") ? Sort.by(sortby).ascending() : Sort.by(sortby).descending();
        Pageable pagedetails = PageRequest.of(pagenumber, pageSize, sortbyandorder);
        Page<Product> page = productRepository.findAll(pagedetails);
        List<Product> products = page.getContent();
        List<ProductDTO> productDTOS = products.stream().map(product -> modelMapper.map(product, ProductDTO.class)).collect(toList());
        ProductResponce productResponce = new ProductResponce();
        productResponce.setContent(productDTOS);
        productResponce.setPagenumber(page.getNumber());
        productResponce.setPagesize(page.getSize());
        productResponce.setTotalElements(page.getTotalElements());
        productResponce.setTotalPages((long) page.getTotalPages());
        productResponce.setLastpage(page.isLast());
        if(products.isEmpty()){
            throw new APIException("Product is empty");
        }

        productResponce.setContent(productDTOS);
        return productResponce;
    }

    @Override
    public ProductResponce searchByCategory(Long categoryId, Integer pagenumber, Integer pagesize, String sortby, String sortorder) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));

        Sort sortbyandorder = sortorder.equalsIgnoreCase("asc") ? Sort.by(sortby).ascending() : Sort.by(sortby).descending();
        Pageable pagedetails = PageRequest.of(pagenumber, pagesize, sortbyandorder);
        Page<Product> page = productRepository.findByCategory_CategoryIdOrderByPriceAsc(categoryId,pagedetails);
        List<Product> products = page.getContent();

        List<ProductDTO> productDTOS = products.stream().map(product -> modelMapper.map(product, ProductDTO.class)).collect(toList());
        ProductResponce productResponce = new ProductResponce();
        productResponce.setContent(productDTOS);
        return productResponce;
    }
    @Override
    public ProductResponce searchBykeyword(String keyword, Integer pagenumber, Integer pagesize, String sortby, String sortorder){

        Sort sortbyandorder = sortorder.equalsIgnoreCase("asc") ? Sort.by(sortby).ascending() : Sort.by(sortby).descending();
        Pageable pagedetails = PageRequest.of(pagenumber, pagesize, sortbyandorder);
        Page<Product> page = productRepository.findByProductNameContainingIgnoreCase(keyword,pagedetails);
        List<Product> products = page.getContent();

        List<ProductDTO> productDTOS = products.stream().map(product -> modelMapper.map(product, ProductDTO.class)).collect(toList());
        ProductResponce productResponce = new ProductResponce();
        productResponce.setContent(productDTOS);
        return productResponce;

    }

    @Override
    public ProductDTO updateProduct(ProductDTO productDTO, Long productId) {
        Product productfromDB = productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
        Product product = modelMapper.map(productDTO, Product.class);

        productfromDB.setProductName(product.getProductName());
        productfromDB.setDescription(product.getDescription());
        productfromDB.setPrice(product.getPrice());
        productfromDB.setDiscount(product.getDiscount());
        productfromDB.setSpecialPrice(product.getSpecialPrice());
        Product  sacedproduct = productRepository.save(productfromDB);
        List<Cart> carts = cartRepository.findCartsByProductId(productId);
        List<CartDTO> cartDTOS = carts.stream().map(cart -> {
            CartDTO cartDTO = modelMapper.map(cart, CartDTO.class);
            List<ProductDTO> products = cart.getCartitems().stream().map(p ->modelMapper.map(p.getProduct(), ProductDTO.class)).collect(toList());
            cartDTO.setProducts(products);
            return cartDTO;
        }).toList();

        cartDTOS.forEach(cart -> cartService.updateProductInCart(cart.getCartId(),productId));

        return modelMapper.map(sacedproduct, ProductDTO.class);
    }

    @Override
    public ProductDTO DeleteProduct(Long productId) {
        Product productfromDB = productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("product","productId",productId));

        List<Cart> carts = cartRepository.findCartsByProductId(productId);
        carts.forEach(cart -> cartService.deleteProductFromCart(cart.getCartId(), productId));

//        productRepository.delete(carts);
//        return modelMapper.map(carts, ProductDTO.class);

        productRepository.delete(productfromDB);
        return modelMapper.map(productfromDB, ProductDTO.class);
    }
    @Override
    public ProductDTO UpdateProductImage(Long productId, MultipartFile Image) throws IOException {
        Product productfromDB = productRepository.findById(productId).orElseThrow(()->new ResourceNotFoundException("product","productId",productId));
        //String path = "E:\\ecom\\ecom\\src\\main\\resources\\static\\images\\products\\";
        String filename = fileService.uploadImage(path,Image);
        productfromDB.setImage(filename);
        Product  savedproduct = productRepository.save(productfromDB);
        return modelMapper.map(savedproduct, ProductDTO.class);
    }


}