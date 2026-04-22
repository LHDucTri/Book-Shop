package com.example.demo.api.controller;


import com.example.demo.api.dto.request.KhachHangCreationRequest;
import com.example.demo.api.dto.request.RegisterRequest;
import com.example.demo.api.entity.KHACHHANG;
import com.example.demo.api.service.BookService;
import com.example.demo.api.service.KhachHangService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping ("/custom")
@RestController
public class KhachHangController {
    @Autowired
    private KhachHangService khachHangService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request)
    {
        khachHangService.handleRegister(request);
        return ResponseEntity.ok("Đăng ký thành công khách hàng");
    }

    @PostMapping
    public KHACHHANG createKH(@RequestBody @Valid KhachHangCreationRequest request)
    {
        // Thực hiện gọi xuống tầng service để xử lý và lưu dữ liệu
        return khachHangService.createKH(request);
    }

    @GetMapping
    List<KHACHHANG> laytatca(){
        return khachHangService.laytatca();
    }

    @GetMapping("/{khachhangId}")
    public KHACHHANG getOneKH(@PathVariable String khachhangId)
    {
        return khachHangService.getOneKH(khachhangId);
    }


    @GetMapping("/search")
    public List<KHACHHANG> getkhachhang(@RequestParam ("keyword") String keyword)
    {
            return khachHangService.searchKH(keyword);
    }

    @PutMapping("/{khachhangId}")
    public KHACHHANG updateKH(@PathVariable String khachhangId, @RequestBody KhachHangCreationRequest request)
    {
        return khachHangService.updateKH(khachhangId, request);
    }

    @DeleteMapping("/{khachhangId}")
    String deleteKH(@PathVariable String khachhangId)
    {
        khachHangService.deleteKH(khachhangId);
        return "Delete Customer Success" ;
    }
}
