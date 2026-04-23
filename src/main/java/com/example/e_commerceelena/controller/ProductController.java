package com.example.e_commerceelena.controller;

import com.example.e_commerceelena.dto.ProductRequest;
import com.example.e_commerceelena.dto.ProductResponse;
import com.example.e_commerceelena.entity.Category;
import com.example.e_commerceelena.entity.Product;
import com.example.e_commerceelena.entity.status.ProductStatus;
import com.example.e_commerceelena.service.CategoryService;
import com.example.e_commerceelena.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @Operation(summary = "Product save", description = "ProductRequest idan vigebt produqtsias da vamatebt shesabamiss kateogriashi da vinaxavt nivts")
    @PostMapping("/admin/create")
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest request){
        return ResponseEntity.ok(productService.createProduct(request));
    }

    @Operation(summary = "All Products", description = "Yvela produqti /orive")
    @GetMapping("/all")
    public ResponseEntity<List<ProductResponse>> getAllProd() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @Operation(summary = "Product by id", description = "Produqti id-it /orive")
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @Operation(summary = "Product seerch by name", description = "Produqti saxelit /orive")
    @GetMapping("/search/name")
    public ResponseEntity<List<ProductResponse>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(productService.getProductsByName(name));
    }

    @Operation(summary = "Productis shenaxva axlis", description = "Produqtis shenaxva/ganaxleba /admini")
    @PutMapping("/admin/update/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    @Operation(summary = "Productis delete ", description = "Produqtis tsashla/ganaxleba /admini")
    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product with this ID: " + id + "  is deleted successfully");
    }

}
