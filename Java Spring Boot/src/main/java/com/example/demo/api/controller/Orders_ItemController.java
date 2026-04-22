package com.example.demo.api.controller;

import com.example.demo.api.dto.request.Orders_ItemCreationRequest;
import com.example.demo.api.entity.ORDERS;
import com.example.demo.api.entity.ORDERS_ITEMS;
import com.example.demo.api.respository.Orders_ItemsRespository;
import com.example.demo.api.service.Orders_ItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/orders_item")
@RestController
public class Orders_ItemController {
    @Autowired
    Orders_ItemService ordersItemService;

    @PostMapping
    public ORDERS_ITEMS createorder_items(@RequestBody @Valid Orders_ItemCreationRequest request)
    {
        return ordersItemService.createOrders_items(request);
    }

    @GetMapping("/history/{makh}")
    List<ORDERS_ITEMS> getHistory(@PathVariable String makh)
    {
        return ordersItemService.getLichSuMuaHang(makh);
    }

    @GetMapping
    List<ORDERS_ITEMS> getorderitems()
    {
        return ordersItemService.laytatca();
    }

    @GetMapping("/search")
    public List<ORDERS_ITEMS> getorderitems(@RequestParam("keyword") String keyword)
    {
        return ordersItemService.searchBykeyword(keyword);
    }

    @PutMapping("/{order_itemId}")
    public ORDERS_ITEMS updateorderitems(@PathVariable String order_itemId, @RequestBody Orders_ItemCreationRequest request)
    {
        return ordersItemService.updateOrders_item(order_itemId, request);
    }

    @DeleteMapping("/{order_itemId}")
    String deleteorderitems(@PathVariable String order_itemId)
    {
        ordersItemService.deleteOrders_item(order_itemId);
        return "success:" +  order_itemId;
    }
}
