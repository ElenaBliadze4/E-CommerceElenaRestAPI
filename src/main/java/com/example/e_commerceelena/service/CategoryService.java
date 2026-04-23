package com.example.e_commerceelena.service;

import com.example.e_commerceelena.dto.CategoryRequest;
import com.example.e_commerceelena.dto.CategoryResponse;
import com.example.e_commerceelena.entity.Category;
import com.example.e_commerceelena.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    //axali kategoriis sheqmna adminis
    public CategoryResponse saveCategory(CategoryRequest request) {
        if (request.getName() == null || request.getName().isEmpty()) {
            throw new IllegalArgumentException("Category name is required!");
        }

        Category category = new Category();
        category.setName(request.getName());

        return mapToResponse(categoryRepository.save(category));
    }

    //orivestvis - yvela kategoriis naxva
    public List<CategoryResponse> getAllCategories(){
        return categoryRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //orivestvi
    public CategoryResponse getCategoryResponseById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
        return mapToResponse(category);
    }

    //orivestivs
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    //orivestvis
    public CategoryResponse getCategoryByName(String name){
        Category category = categoryRepository.findByName(name)
                .orElseThrow(()-> new RuntimeException("Category with this name " + name + " not found"));
        return mapToResponse(category);
    }

    @Transactional
    public CategoryResponse updateCategoryByName(String oldName, String newName) {
        Category category = categoryRepository.findByName(oldName)
                .orElseThrow(() -> new RuntimeException("Category '" + oldName + "' not found"));

        category.setName(newName);
        return mapToResponse(categoryRepository.save(category));
    }

    @Transactional
    public void deleteCategoryByName(String name) {
        Category category = categoryRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Category with this '" + name + "' name is not found for deleting"));

        categoryRepository.delete(category);
    }

    //maperi
    public CategoryResponse mapToResponse(Category category) {
        CategoryResponse response = new CategoryResponse();
        response.setId(category.getId());
        response.setName(category.getName());
        return response;
    }

}
