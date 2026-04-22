package com.example.demo.api.controller;

import com.example.demo.api.dto.request.Cart_ItemsCreationRequest;
import com.example.demo.api.entity.CART_ITEMS;
import com.example.demo.api.entity.ORDERS_ITEMS;
import com.example.demo.api.service.Cart_ItemsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/cart_items")
@RestController
public class Cart_ItemsController {
    @Autowired
    private Cart_ItemsService cartItemsService;


    @GetMapping("/all")
    public ResponseEntity<List<CART_ITEMS>> getAllItems()
    {
        return ResponseEntity.ok(cartItemsService.laytatca());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Cart_ItemsCreationRequest request, @RequestParam String makh)
    {
        try{
            CART_ITEMS saveItem= cartItemsService.addOrUpdateItem(request, makh);
            return ResponseEntity.ok(saveItem);
        }catch (RuntimeException e)
        {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }

    @PostMapping("/update-quantity")
    public ResponseEntity <?>updateQuantity (@RequestBody Cart_ItemsCreationRequest request)
    {
        try{
            CART_ITEMS cart_items=cartItemsService.updatesoluong(request);
            return ResponseEntity.ok(cart_items);
        }
        catch (RuntimeException e)
        {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @GetMapping("/by-khachhang")
    public ResponseEntity<List<CART_ITEMS>> getbyKH(@RequestParam String makh)
    {
        return ResponseEntity.ok(cartItemsService.layTheoKhachHang(makh));
    }

    @PostMapping
    public CART_ITEMS createcartItems(@RequestBody @Valid Cart_ItemsCreationRequest request)
    {
        return cartItemsService.createcart_itmes(request);
    }

    @GetMapping
    List<CART_ITEMS> getcartitems()
    {
        return cartItemsService.laytatca();
    }

    @GetMapping("/search")
    public List<CART_ITEMS> getcartitems(@RequestParam("keyword") String keyword)
    {
        return cartItemsService.searchBykeyword(keyword);
    }

    @PutMapping("/{cart_itemId}")
    public CART_ITEMS updatecartItems(@PathVariable String cart_itemId, @RequestBody Cart_ItemsCreationRequest request)
    {
        return cartItemsService.updatecart_items(cart_itemId, request);
    }

    @DeleteMapping("/{cart_itemId}")
    String deleteCartItems(@PathVariable String cart_itemId)
    {
        cartItemsService.deletecart_items(cart_itemId);
        return "delete successfully" +cart_itemId;
    }
}
