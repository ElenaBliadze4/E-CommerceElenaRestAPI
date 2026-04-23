package com.example.e_commerceelena.controller;

import com.example.e_commerceelena.dto.OrderItemResponse;
import com.example.e_commerceelena.dto.OrderRequest;
import com.example.e_commerceelena.dto.OrderResponse;
import com.example.e_commerceelena.entity.Order;
import com.example.e_commerceelena.entity.status.OrderStatus;
import com.example.e_commerceelena.service.OrderItemService;
import com.example.e_commerceelena.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = " Create order", description = " Orderis sheqmna moxm an orive")
    @PostMapping("/create")
    public ResponseEntity<OrderResponse>createOrder(@RequestBody OrderRequest request) {
        return ResponseEntity.ok(orderService.createOrder(request.getCustomerId(), request.getItems()));
    }

    @Operation(summary = "All Orders", description = "All orders / adminma rom naxos" )
    @GetMapping("/admin/all")
    public ResponseEntity<List<OrderResponse>> getAllOrders(){
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @Operation(summary = "Order search by id", description = "Orderis naxva momxmareblis idis mixedvit ")
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<OrderResponse>> getOrdersByCustomer(@PathVariable Long customerId){
        return ResponseEntity.ok(orderService.getOrdersByCustomer(customerId));
    }

    @Operation(summary = "Order update", description = "Ordershi tsvlilebis shetana orderis id-is mixedvit/admin ")
    @PatchMapping("/admin/{orderId}/status")
    public ResponseEntity<OrderResponse> updateStatus(
            @PathVariable Long orderId,
            @RequestParam OrderStatus newStatus){
        return ResponseEntity.ok(orderService.updateOrderStatus(orderId, newStatus));
    }

    @Operation(summary = "Order delete", description = "Orderis tsashla orderis id-is mixedvit/admin ")
    @DeleteMapping("/admin/delete/{orderId}")
    public ResponseEntity<String> deleteOrder(@PathVariable Long orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.ok("Order with this id: " + orderId + " succesfully deleted.");
    }

}
