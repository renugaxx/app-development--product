package com.examly.springapp.service;
import com.examly.springapp.model.Categories;
import com.examly.springapp.repository.CategoriesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriesService {
    @Autowired private CategoriesRepo repo;
    public Categories createCategory(Categories c) { return repo.save(c); }
    public List<Categories> getAllCategories() { return repo.findAll(); }
    public Categories getCategoryById(Long id) { return repo.findById(id).orElse(null); }
    public Categories updateCategory(Long id, Categories c) {
        // c.setId(id);
         return repo.save(c);
    }
    public void deleteCategory(Long id) { repo.deleteById(id); }
}
