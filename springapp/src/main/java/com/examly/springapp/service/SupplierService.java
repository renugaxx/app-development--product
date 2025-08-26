package com.examly.springapp.service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepo supplierRepo;

    public Supplier addSupplier(Supplier supplier) {
        return supplierRepo.save(supplier);
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepo.findAll();
    }

    public Supplier getSupplier(Long id) {
        return supplierRepo.findById(id).orElse(null);
    }

    public Supplier updateSupplier(Long id, Supplier supplier) {
        // supplier.setId(id);
        return supplierRepo.save(supplier);
    }

    public String deleteSupplier(Long id) {
        supplierRepo.deleteById(id);
        return "Deleted successfully";
    }
}
