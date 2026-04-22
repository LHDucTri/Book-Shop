package com.example.demo.api.controller;

import com.example.demo.api.dto.request.OrdersCreationRequest;
import com.example.demo.api.entity.ORDERS;
import com.example.demo.api.service.OrdersService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/orders")
@RestController
public class OrdersController {
    @Autowired
    OrdersService ordersService;

    @PostMapping
    public ORDERS createOrders(@RequestBody @Valid OrdersCreationRequest request)
    {
        // Thực hiện gọi xuống tầng service để xử lý và lưu dữ liệu
        return ordersService.createOrders(request);
    }

    @GetMapping
    List<ORDERS> getorder()
    {
        return ordersService.laytatca();
    }

    @GetMapping("/search")
    public List<ORDERS> searchBykeyword(@RequestParam("keyword") String keyword)
    {
        return ordersService.searchKeyword(keyword);
    }

    @GetMapping("/{orderId}")
    public ORDERS getOneOrder(@PathVariable String orderId) {
        return ordersService.getOneorder(orderId);
    }


    @PutMapping("/{orderId}")
    public ORDERS updateOrder(@PathVariable String orderId, @RequestBody OrdersCreationRequest request)
    {
        return ordersService.updateOrder(orderId, request);
    }

    @DeleteMapping("/{order_itemsId}")
    String deleteOrders(@PathVariable String order_itemsId)
    {
        ordersService.deleteOrder(order_itemsId);
        return "Deleted correctly" +order_itemsId;
    }
}
