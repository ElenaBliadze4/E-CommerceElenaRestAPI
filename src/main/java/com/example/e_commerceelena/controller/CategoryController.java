package com.example.e_commerceelena.controller;

import com.example.e_commerceelena.dto.CategoryRequest;
import com.example.e_commerceelena.dto.CategoryResponse;
import com.example.e_commerceelena.entity.Category;
import com.example.e_commerceelena.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @Operation(summary = "Create Category",description = "Categoriis sheqmna adminis mier")
    @PostMapping("/admin/create")
    public ResponseEntity<CategoryResponse>createCategory(@RequestBody CategoryRequest request){
        return ResponseEntity.ok(categoryService.saveCategory(request));
    }

    @Operation(summary = "All categories",description = "Yvela kategoriis naxva, orive")
    @GetMapping("/all")
    public ResponseEntity<List<CategoryResponse>>getAllCategories(){
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @Operation(summary = "Id is mixedvit dzebna",description = "Id is mixedvit dzebna categoriis, orive")
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse>getById(@PathVariable Long id){
        return ResponseEntity.ok(categoryService.getCategoryResponseById(id));
    }

    @Operation(summary = "Saxelis is mixedvit dzebna",description = "Mail is mixedvit dzebna categoriis, orive")
    @GetMapping("/search")
    public ResponseEntity<CategoryResponse>getByName(@RequestParam String name){
        return ResponseEntity.ok(categoryService.getCategoryByName(name));
    }

    @Operation(summary = "Category Update",description = "Categoriis ganaxleba, saxelis shetsvla/admini")
    @PutMapping("/admin/update")
    public ResponseEntity<CategoryResponse>updateCategory(
            @RequestParam String oldName,
            @RequestParam String newName){
        return ResponseEntity.ok(categoryService.updateCategoryByName(oldName, newName));
    }

    @Operation(summary = "Delete Category",description = "Categoriis tsashla saxelis mixedvit/admini")
    @DeleteMapping("/admin/delete/{name}")
    public ResponseEntity<String>deleteCategory(@PathVariable String name){
        categoryService.deleteCategoryByName(name);
        return ResponseEntity.ok("Category '" + name + "' deleted successfully!");
    }

}
