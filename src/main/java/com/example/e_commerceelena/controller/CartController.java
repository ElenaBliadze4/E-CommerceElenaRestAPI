package com.example.e_commerceelena.controller;

import com.example.e_commerceelena.dto.CartRequest;
import com.example.e_commerceelena.dto.CartResponse;
import com.example.e_commerceelena.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @Operation(summary = "Get Cart", description = "Cart is naxva cartis id is mixedvit")
    @GetMapping("/{customerId}")
    public ResponseEntity<CartResponse> getCart(@PathVariable Long customerId) {
        return ResponseEntity.ok(cartService.mapToResponse(cartService.getCartByCustomer(customerId)));
    }

    @Operation(summary = "Add Product", description = "Nivtis kalatashi damateba")
    @PostMapping("/add")
    public ResponseEntity<String> addToCart(@RequestBody CartRequest request) {
        cartService.addProductToCart(request.getCustomerId(), request.getProductId(), request.getQuantity());
        return ResponseEntity.ok("Product added to cart successfully!");
    }

    @Operation(summary = "Update Quantity", description = "Nivtis raodenobis martva")
    @PutMapping("/update")
    public ResponseEntity<CartResponse> updateQuantity(
            @RequestParam Long customerId,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {
        cartService.updateItemQuantity(customerId, productId, quantity);
        return ResponseEntity.ok(cartService.mapToResponse(cartService.getCartByCustomer(customerId)));
    }

    @Operation(summary = "Remove Item", description = "Erti nivtis tsashla")
    @DeleteMapping("/remove/{customerId}/{orderItemId}")
    public ResponseEntity<String> removeItem(
            @PathVariable Long customerId,
            @PathVariable Long orderItemId) {
        cartService.removeItemFromCart(customerId, orderItemId);
        return ResponseEntity.ok("Item removed from cart");
    }

    @Operation(summary = "Clear Cart", description = "yvela nivtis tsashla")
    @DeleteMapping("/clear/{customerId}")
    public ResponseEntity<String> clearCart(@PathVariable Long customerId) {
        cartService.clearCart(customerId);
        return ResponseEntity.ok("Cart cleared successfully!");
    }
}
