package com.examly.springapp.service;

import com.examly.springapp.model.Supplier;
import com.examly.springapp.repository.SupplierRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepo supplierRepository;

    public Supplier createSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    public Supplier getSupplier(Long id) {
        return supplierRepository.findById(id).orElse(null);
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Supplier updateSupplier(Long id, Supplier updated) {
        Supplier supplier = getSupplier(id);
        if (supplier != null) {
            supplier.setName(updated.getName());
            supplier.setContactPerson(updated.getContactPerson());
            supplier.setEmail(updated.getEmail());
            supplier.setPhoneNumber(updated.getPhoneNumber());
            return supplierRepository.save(supplier);
        }
        return null;
    }

    public String deleteSupplier(Long id) {
        supplierRepository.deleteById(id);
        return("Supplier Deleted successfully");
    }
}
