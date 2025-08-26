package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public String deleteProduct(Long id) {
        productRepo.deleteById(id);
        return "Deleted successfully";
    }

    public Product updateProduct(Long id, Product product) {
        product.setProductId(id);
        return productRepo.save(product);
    }

    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }
    public List<Product> findByQuantityLessThan(int quantity) {
    return productRepo.findByProductQuantityLessThan(quantity);
}

    public List<Product> getLowStockProducts() {
        return findByQuantityLessThan(10); // Example threshold for low stock
    }

}
