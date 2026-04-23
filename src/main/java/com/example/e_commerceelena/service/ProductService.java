package com.example.e_commerceelena.service;

import com.example.e_commerceelena.dto.ProductRequest;
import com.example.e_commerceelena.dto.ProductResponse;
import com.example.e_commerceelena.entity.Category;
import com.example.e_commerceelena.entity.Product;
import com.example.e_commerceelena.entity.status.ProductStatus;
import com.example.e_commerceelena.repository.CategoryRepository;
import com.example.e_commerceelena.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    //yvela
    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //yvela
    public ProductResponse getProductById(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product with id " + id + " not found"));
        return mapToResponse(product);
    }

    public Product getProductEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    //yvela
    public List<ProductResponse> getProductsByName(String name){
        return productRepository.findByNameContainingIgnoreCase(name).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        // Validatsia
        if (request.getPrice() != null && request.getPrice() < 0) {
            throw new IllegalArgumentException("Price can't be negative!");
        }
        if (request.getName() == null || request.getName().isEmpty()) {
            throw new IllegalArgumentException("Product name is required!");
        }

        // movdzebnot kategoria
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + request.getCategoryId()));

        // shevqmnat entity
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setCategory(category);

        // statusis shemowmeba
        if (request.getStatus() != null) {
            product.setStatus(request.getStatus());
        } else {
            //defaultad chawodebuli statusi productis
            product.setStatus(ProductStatus.Available);
        }

       //shevinaxot producti
        Product savedProduct = productRepository.save(product);
        return mapToResponse(savedProduct);
    }


//    @Transactional
//    //saadmine logika (produqtis shenaxva,damateba)
//    public ProductResponse saveProduct(ProductRequest request){
//        if (request.getPrice() != null && request.getPrice() < 0 ){
//            throw new IllegalArgumentException("Price can't be negative!");
//        }
//        // saxelis shemowmeba
//        if (request.getName() == null || request.getName().isEmpty()) {
//            throw new IllegalArgumentException("Product name is required!");
//        }
//        Category category = categoryRepository.findById(request.getCategoryId())
//                .orElseThrow(() -> new RuntimeException("Category not found with id: " + request.getCategoryId()));
//
//        // Entitis shemna da dtos infoti shevseba
//        Product product = new Product();
//        product.setName(request.getName());
//        product.setPrice(request.getPrice());
//        product.setCategory(category);
//
//        // statusi
//        if (request.getStatus() != null) {
//            product.setStatus(ProductStatus.valueOf(request.getStatus()));
//        } else {
//            product.setStatus(ProductStatus.Available);
//        }
//
//        Product savedProduct = productRepository.save(product);
//        return mapToResponse(savedProduct);
//    }

    //adminis logika (washla)
    public void deleteProduct(Long id){
        if (!productRepository.existsById(id)){
            throw new RuntimeException("Couldn't delete cause product not found");
        }
        productRepository.deleteById(id);
    }

    // adminis rom daapdeitos - ganaaxlos produqtsia
    public ProductResponse updateProduct(Long id, ProductRequest request){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found for update"));

        if (request.getName() != null) product.setName(request.getName());
        if (request.getPrice() != null) {
            if (request.getPrice() < 0) throw new IllegalArgumentException("Price negative!");
            product.setPrice(request.getPrice());
        }

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("New category not found"));
            product.setCategory(category);
        }

        return mapToResponse(productRepository.save(product));
    }

    public Product getProductByIdForUpdate(Long id) {
        return productRepository.findByIdWithLock(id)
                .orElseThrow(() -> new RuntimeException("Product is not found for updating"));
    }

    public ProductResponse mapToResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());

        if (product.getStatus() != null) {
            response.setStatus(product.getStatus());
        }

        if (product.getCategory() != null) {
            response.setCategoryName(product.getCategory().getName());
        } else {
            response.setCategoryName("Without category");
        }

        return response;
    }

}
