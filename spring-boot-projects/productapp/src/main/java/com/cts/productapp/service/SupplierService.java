package com.cts.productapp.service;

import com.cts.productapp.dto.SupplierDTO;
import com.cts.productapp.exceptions.RecordNotFoundException;
import com.cts.productapp.model.Product;
import com.cts.productapp.model.Supplier;
import com.cts.productapp.repository.SupplierRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SupplierService {

    private SupplierRepository supplierRepository;

    private ModelMapper modelMapper;

    public SupplierService(SupplierRepository supplierRepository, ModelMapper modelMapper) {
        this.supplierRepository = supplierRepository;
        this.modelMapper = modelMapper;
    }

    public List<SupplierDTO> findAllSupplier() {
        return supplierRepository.findAll()
                .stream()
                .map(supplier -> modelMapper.map(supplier, SupplierDTO.class))
                .toList();
    }

    public SupplierDTO findSupplierById(int id) {
        Supplier supplier = supplierRepository.findById(id).orElseThrow(
                () -> new RecordNotFoundException("Supplier with Id " + id + " not found.")
        );

        return modelMapper.map(supplier,SupplierDTO.class);
    }

    public void deleteSupplierById(int id) {
        if(supplierRepository.existsById(id)) {
            supplierRepository.deleteById(id);
        } else {
            throw new RecordNotFoundException("Supplier with Id " + id + " not found");
        }
    }

    public SupplierDTO updateSupplier(int id, SupplierDTO supplierDTO) {
        Supplier supplier = modelMapper.map(findSupplierById(id), Supplier.class);

        if (supplierDTO.getName() != null) {
            supplier.setName(supplierDTO.getName());
        }
        if (supplierDTO.getLocation() != null) {
            supplier.setLocation(supplierDTO.getLocation());
        }
        if (supplierDTO.getProducts() != null && !supplierDTO.getProducts().isEmpty()) {
            var products = supplierDTO.getProducts()
                    .stream()
                    .map((productDTO)->modelMapper.map(productDTO, Product.class))
                            .toList();
            supplier.setProducts(products);
        }

        return modelMapper.map(supplierRepository.save(supplier), SupplierDTO.class);
    }

    public SupplierDTO saveSupplier(SupplierDTO supplierDTO) {
        Supplier supplier = modelMapper.map(supplierDTO, Supplier.class);
        return modelMapper.map(supplierRepository.save(supplier),SupplierDTO.class);
    }
}
