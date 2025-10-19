package com.cts.productapp.api;

import com.cts.productapp.dto.SupplierDTO;
import com.cts.productapp.service.SupplierService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/suppliers")
public class SupplierController {

    private final SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public List<SupplierDTO> findAllSupplier() {
        return supplierService.findAllSupplier();
    }

    @PostMapping
    public SupplierDTO saveSupplier(@RequestBody SupplierDTO supplierDTO) {
        return supplierService.saveSupplier(supplierDTO);
    }

    @GetMapping("/{id}")
    public SupplierDTO findSupplierById(@PathVariable int id){
        return supplierService.findSupplierById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteSupplierById(@PathVariable int id) {
        supplierService.deleteSupplierById(id);
    }

    @PatchMapping("/{id}")
    public SupplierDTO updateSupplier(@PathVariable int id, @RequestBody SupplierDTO supplierDTO) {
        return supplierService.updateSupplier(id, supplierDTO);
    }

}
