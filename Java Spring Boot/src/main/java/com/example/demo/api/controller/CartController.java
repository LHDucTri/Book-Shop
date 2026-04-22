package com.example.demo.api.controller;


import com.example.demo.api.dto.request.CartCreationRequest;
import com.example.demo.api.entity.BOOK;
import com.example.demo.api.entity.CARTS;
import com.example.demo.api.service.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/cart")
@RestController
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping
    public CARTS createCart(@RequestBody @Valid CartCreationRequest request)
    {
        // Thực hiện gọi xuống tầng service để xử lý và lưu dữ liệu
        return cartService.createCart(request);
    }


    @GetMapping
    List<CARTS> laytatca(){
        return cartService.laytatca();
    }

    @GetMapping("/search")
    public List<CARTS> searchKeyword(@RequestParam("keyword") String keyword)
    {
        return cartService.searchKeyword(keyword);
    }

    @PutMapping("/{cartId}")
    CARTS updateCart(@PathVariable String cartId, @RequestBody CartCreationRequest request)
    {
        return cartService.updateCart(cartId, request);
    }

    @DeleteMapping("/{cartId}")
    String deleteCart(@PathVariable String cartId)
    {
        cartService.deleteCart(cartId);
        return "deleted correctly" + cartId;
    }
}


