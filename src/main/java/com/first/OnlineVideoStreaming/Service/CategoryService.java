package com.first.OnlineVideoStreaming.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.first.OnlineVideoStreaming.Entity.CategoryEntity;
import com.first.OnlineVideoStreaming.repository.CategoryRepository;
@Service
public class CategoryService {
	@Autowired
    private CategoryRepository categoryRepository;

    public List<CategoryEntity> getAllCategories() {
        return categoryRepository.findAll();
    }

    public CategoryEntity getCategoryById(int id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public String addCategory(CategoryEntity category) {
        categoryRepository.save(category);
        return "Category added successfully!";
    }

    public String updateCategory(int id, CategoryEntity category) {
        if (categoryRepository.existsById(id)) {
            category.setId(id);
            categoryRepository.save(category);
            return "Category updated successfully!";
        }
        return "Category not found!";
    }

    public String deleteCategory(int id) {
        if (categoryRepository.existsById(id)) {
            categoryRepository.deleteById(id);
            return "Category deleted successfully!";
        }
        return "Category not found!";
    }

}
