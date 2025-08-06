package com.examly.springapp.service;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    @Autowired private ProductRepo repo;
    public Product addProduct(Product p) { return repo.save(p); }
    public List<Product> getAllProducts() { return repo.findAll(); }
    public Product getProductById(Long id) { return repo.findById(id).orElse(null); }
    public Product updateProduct(Long id, Product p) { p.setProductId(id); return repo.save(p); }
    public void deleteProduct(Long id) { repo.deleteById(id); }
}
