package com.example.inventory_management.service;

import com.example.inventory_management.dao.CategoryRepository;
import com.example.inventory_management.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public Category createCategory(Category category) {
        if (categoryRepository.findByCategoryCode(category.getCategoryCode()).isPresent()) {
            throw new IllegalArgumentException("Le code '" + category.getCategoryCode() + "' existe déjà");
        }
        return categoryRepository.save(category);
    }

    public Category updateCategory(Category category) {
        return categoryRepository.save(category);
    }

    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    public Optional<Category> getCategoryByCode(String code) {
        return categoryRepository.findByCategoryCode(code);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public List<Category> getActiveCategories() {
        return categoryRepository.findByActiveTrueOrderByDisplayOrderAsc();
    }

    public List<Category> searchCategories(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return categoryRepository.findAll();
        }
        return categoryRepository.searchCategories(keyword);
    }

    public void deleteCategory(Long id) {
        long productCount = categoryRepository.countProductsByCategoryId(id);
        if (productCount > 0) {
            throw new IllegalStateException("Impossible de supprimer cette catégorie car elle contient " + productCount + " produit(s)");
        }
        categoryRepository.deleteById(id);
    }

    public void toggleCategoryStatus(Long id, boolean active) {
        categoryRepository.updateActiveStatus(id, active);
    }
}