package com.example.e_commerceelena.service;

import com.example.e_commerceelena.service.ProductService;
import com.example.e_commerceelena.dto.CartResponse;
import com.example.e_commerceelena.dto.ProductResponse;
import com.example.e_commerceelena.entity.Cart;
import com.example.e_commerceelena.entity.OrderItem;
import com.example.e_commerceelena.entity.Product;
import com.example.e_commerceelena.repository.CartRepository;
import com.example.e_commerceelena.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;



@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final ProductService productService;

    //orive
    public Cart getCartByCustomer(Long customerId){
        return cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new RuntimeException("Cart for this user " + customerId + " is not found"));
    }

    //customeristvis
    @Transactional
    public void addProductToCart(Long customerId, Long productId, Integer quantity) {
        Cart cart = cartRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new RuntimeException("Cart is not found"));

        Product product = productService.getProductEntityById(productId);
        OrderItem newItem = new OrderItem();
        newItem.setProduct(product);
        newItem.setQuantity(quantity);
        newItem.setPrice(product.getPrice());
        newItem.setCart(cart);

        cart.getItems().add(newItem);
        cartRepository.save(cart);
    }

    //customer
    @Transactional
    public void removeItemFromCart(Long customerId, Long orderItem){
        Cart cart = getCartByCustomer(customerId);

        cart.getItems().removeIf(item -> item.getId().equals(orderItem));

        cartRepository.save(cart);
    }

    //customer
    @Transactional
    public void updateItemQuantity(Long customerId, Long productId, Integer newQuantity) {
        Cart cart = getCartByCustomer(customerId);

        // OrderItem shi movdzebnot sawiro nivti
        boolean found = false;
        for (OrderItem item : cart.getItems()) {
            if (item.getProduct().getId().equals(productId)) {
                if (newQuantity <= 0) {
                    // chemi minus plusebi
                    cart.getItems().remove(item);
                } else {
                    // ganaxleba
                    item.setQuantity(newQuantity);
                }
                found = true;
                break;
            }
        }
        if (!found) {
            throw new RuntimeException("Product with ID " + productId + " not found in your cart");
        }
        cartRepository.save(cart);
    }

    //sistemistvis rom rom gaformdeba chemi yidva waishalos sistemidan moqmedeba
    @Transactional
    public void clearCart(Long customerId){
        Cart cart = getCartByCustomer(customerId);
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    public CartResponse mapToResponse(Cart cart) {
        CartResponse response = new CartResponse();
        response.setCartId(cart.getId());

        List<ProductResponse> productResponses = cart.getItems().stream()
                .map(item -> productService.mapToResponse(item.getProduct()))
                .collect(Collectors.toList());

        response.setProducts(productResponses);
        double total = cart.getItems().stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
        response.setTotalSum(total);

        return response;
    }
}
