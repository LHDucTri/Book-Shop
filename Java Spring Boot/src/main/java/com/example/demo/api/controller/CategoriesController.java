package com.example.demo.api.controller;

import com.example.demo.api.dto.request.CategoriesRequest;
import com.example.demo.api.entity.CATEGORIES;
import com.example.demo.api.service.CategoriesService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/categories")
@RestController
public class CategoriesController {

    @Autowired
    private CategoriesService categoriesService;

    @PostMapping
    public CATEGORIES createTL(@RequestBody @Valid CategoriesRequest request) {
        // Thực hiện gọi xuống tầng service để xử lý và lưu dữ liệu
        return categoriesService.createTL(request);
    }

    @GetMapping
    List<CATEGORIES> getcate(){
        return categoriesService.laytatca();
    }

    @GetMapping("/search")
    public List<CATEGORIES> getcate(@RequestParam("keyword") String keyword)
    {
        return categoriesService.searchBykeyword(keyword);
    }

    @PutMapping("/{cateId}")
    public CATEGORIES updateCate(@PathVariable String cateId, @RequestBody CategoriesRequest request)
    {
        return categoriesService.updateCate(cateId,request);
    }

    @DeleteMapping("/{cateId}")
    String deleteCate(@PathVariable String cateId)
    {
        categoriesService.deleteCate(cateId);
        return "Delete Success" + cateId;
    }
}
