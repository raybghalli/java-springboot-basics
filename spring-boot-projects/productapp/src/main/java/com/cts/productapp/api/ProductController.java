package com.cts.productapp.api;

import com.cts.productapp.dto.ProductDTO;
import com.cts.productapp.exceptions.RecordNotFoundException;
import com.cts.productapp.model.Product;
import com.cts.productapp.repository.ProductRepository;
import com.cts.productapp.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(code= HttpStatus.CREATED)
    public ProductDTO saveProduct(@RequestBody ProductDTO productDTO) {

        return productService.saveProduct(productDTO);
    }

    @GetMapping
    public List<ProductDTO> getAllProducts(){

        return productService.findAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable int id){
        return productService.findProductById(id);
    }

    @DeleteMapping("/{id}")
    public void  deleteProduct(@PathVariable int id) {
        productService.deleteProductById(id);
    }

    @PatchMapping("/{id}")
    public ProductDTO updateProduct(@PathVariable int id, @RequestBody ProductDTO productDTO) {
        return productService.updateProduct(id, productDTO);
    }
}
