package com.first.OnlineVideoStreaming.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.first.OnlineVideoStreaming.Entity.CategoryEntity;
import com.first.OnlineVideoStreaming.Service.CategoryService;
@RestController
@RequestMapping("/categories")
public class CategoryController {
	@Autowired
    private CategoryService categoryService;

    @GetMapping("/all")
    public List<CategoryEntity> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public CategoryEntity getCategoryById(@PathVariable int id) {
        return categoryService.getCategoryById(id);
    }

    @PostMapping("/add")
    public String addCategory(@RequestBody CategoryEntity category) {
        return categoryService.addCategory(category);
    }

    @PutMapping("/update/{id}")
    public String updateCategory(@PathVariable int id, @RequestBody CategoryEntity category) {
        return categoryService.updateCategory(id, category);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCategory(@PathVariable int id) {
        return categoryService.deleteCategory(id);
    }

}
