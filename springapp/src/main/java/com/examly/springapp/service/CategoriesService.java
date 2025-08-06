package com.examly.springapp.service;

import com.examly.springapp.model.Categories;
import com.examly.springapp.repository.CategoriesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriesService {

    @Autowired
    private CategoriesRepo categoriesRepo;

    public Categories addCategory(Categories category) {
        return categoriesRepo.save(category);
    }

    public List<Categories> getAllCategories() {
        return categoriesRepo.findAll();
    }

    public Categories getCategoryById(Long id) {
        return categoriesRepo.findById(id).orElse(null);
    }

    public Categories updateCategory(Long id, Categories updatedCategory) {
        updatedCategory.setId(id);
        return categoriesRepo.save(updatedCategory);
    }

    public String deleteCategory(Long id) {
        if (categoriesRepo.existsById(id)) {
            categoriesRepo.deleteById(id);
        } else {
            throw new RuntimeException("Category with ID " + id + " does not exist.");
        }
        return("deleted successfully");
    }
}
