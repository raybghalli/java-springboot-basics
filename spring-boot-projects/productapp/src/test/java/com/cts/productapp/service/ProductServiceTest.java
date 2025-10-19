package com.cts.productapp.service;

import com.cts.productapp.model.Product;
import com.cts.productapp.repository.ProductRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    ProductRepository productRepo;

    @InjectMocks
    ProductService service;

    @Test
    void saveProduct() {
        Product product = new Product();
        product.setId(1);
        product.setName("TestProduct");
        product.setDescription("Product description");
        product.setPrice(50000);

        Mockito.when(productRepo.save(product)).thenReturn(product);
        Assertions.assertEquals(product, productRepo.save(product));

        //Mockito.verify(productRepo.save(product));
    }

    @Test
    void findAllProducts() {
    }

    @Test
    void findProductById() {
    }

    @Test
    void deleteProductById() {
    }

    @Test
    void updateProduct() {
    }
}