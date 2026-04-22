package com.example.demo.api.controller;

import com.example.demo.api.dto.request.LoginRequest;
import com.example.demo.api.dto.request.UserCreationRequest;
import com.example.demo.api.entity.USER;
import com.example.demo.api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/user")
@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public USER createUser(@RequestBody @Valid UserCreationRequest request)
    {
        // Thuc hien goi xuong tang service de goi va luu du lieu
        return userService.createUser(request);
    }

    @GetMapping
    List<USER> Laytatca()
    {
        return userService.Laytatca();
    }

    @GetMapping("/search")
    List<USER> searchBykeyword(@RequestParam("keyword") String keyword)
    {
        return userService.searchBykeyword(keyword);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request)
    {
        try{
            var result= userService.login(request);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    @GetMapping("/{userId}")
    public USER getOne(@PathVariable String userId)
    {
        return userService.getOneUser(userId);
    }

    @PutMapping("/{userId}")
    public USER updateUser(@PathVariable String userId, @RequestBody UserCreationRequest request)
    {
        return userService.updateUser(userId, request);
    }

//    @PutMapping("/{userId}")
//    public USER passwordUpdate(@PathVariable String userId, @RequestBody UserCreationRequest request)
//    {
//        return userService.updatePassword(userId, request);
//    }

    @DeleteMapping("/{userId}")
    String deleteUser(@PathVariable String userId)
    {
        userService.deleteUser(userId);
        return "Delete correctly" +userId;
    }

}



