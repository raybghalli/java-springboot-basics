package com.cts.productapp.service;

import com.cts.productapp.dto.ProductDTO;
import com.cts.productapp.dto.SupplierDTO;
import com.cts.productapp.exceptions.RecordNotFoundException;
import com.cts.productapp.model.Product;
import com.cts.productapp.model.Supplier;
import com.cts.productapp.repository.ProductRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public ProductService(ProductRepository productRepository, @Autowired(required = false) ModelMapper modelMapper) {
        this.productRepository = productRepository;
        this.modelMapper = modelMapper;
        System.out.println("ModelMapper instance hash: " + modelMapper.hashCode());
    }

    public ProductDTO saveProduct(ProductDTO productDTO) {

        modelMapper.getConfiguration().setFieldMatchingEnabled(true)
                .setFieldAccessLevel(org.modelmapper.config.Configuration.AccessLevel.PRIVATE);

        Product product = modelMapper.map(productDTO, Product.class);
        Product savedProduct = productRepository.save(product);

        return modelMapper.map(product, ProductDTO.class);
    }

    public List<ProductDTO> findAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .toList();
    }

    public ProductDTO findProductById(int id) {
         Product product= productRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Product with ID " + id + " not found!"));
         ProductDTO dto = modelMapper.map(product, ProductDTO.class);

        Supplier supplier = product.getSupplier();
        if (supplier != null) {
            SupplierDTO supplierDTO = modelMapper.map(supplier, SupplierDTO.class);
            dto.setSupplierDTO(supplierDTO);
        }

        return dto;
    }

    public void deleteProductById(int id) {
        if(productRepository.existsById(id)) {
            productRepository.deleteById(id);
        }else {
            throw new RecordNotFoundException("Product with ID " + id + " not found!");
        }
    }

    public ProductDTO updateProduct(int id, ProductDTO productDTO) {
        if(!productRepository.existsById(id)) {
            throw new RecordNotFoundException("Product with ID " + id + " not found!");
        }

        Product productToUpdate = productRepository.findById(id).get();
        if(productDTO.getName() != null) {
            productToUpdate.setName(productDTO.getName());
        }
        if(productDTO.getDescription() != null) {
            productToUpdate.setDescription(productDTO.getDescription());
        }
        if(productDTO.getPrice() != 0) {
            productToUpdate.setPrice(productDTO.getPrice());
        }

        Product savedProduct = productRepository.save(productToUpdate);
        return modelMapper.map(savedProduct, ProductDTO.class);
    }
}
