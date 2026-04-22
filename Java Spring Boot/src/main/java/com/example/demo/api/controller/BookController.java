package com.example.demo.api.controller;

import com.example.demo.api.dto.request.BookCreationRequest;
import com.example.demo.api.dto.request.KhachHangCreationRequest;
import com.example.demo.api.entity.BOOK;
import com.example.demo.api.entity.KHACHHANG;
import com.example.demo.api.service.BookService;
import com.example.demo.api.service.KhachHangService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.print.Book;
import java.io.File;
import java.io.IOException;
import java.util.List;

import java.awt.*;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/book")
@RestController
public class BookController {
    @Autowired
    private BookService bookService;

    //------------------ TABLE BOOK---------------- //
    //Tao Book
    @PostMapping
    public BOOK createBook(@RequestBody @Valid BookCreationRequest request)
    {
        // Thực hiện gọi xuống tầng service để xử lý và lưu dữ liệu
        return bookService.createBook(request);
    }

    @GetMapping
    List<BOOK> getBook(){
        return bookService.getBook();
    }

    @GetMapping("/search")
    public List<BOOK> searchBook(@RequestParam("keyword") String keyword)
    {
        return bookService.searchBook(keyword);
    }

    //Nen dung RequestParam
    @PutMapping("/{bookId}")
    BOOK updateBook(@PathVariable String bookId, @RequestBody BookCreationRequest request)
    {
      return bookService.updateBook(bookId, request);
    }

    @DeleteMapping("/{bookId}")
    String DeleteBook(@PathVariable String bookId)
    {
        bookService.deleteBook(bookId);
        return "Xóa thành công sách có mã:" +bookId;
    }

    //Ham xu ly anh
    @PostMapping("/upload")
    @ResponseBody
    public String uploadFile(@RequestParam("file") MultipartFile file)
    {
        try{
            // 1. Thư mục lưu trữ (Nên để ngoài src để tránh bị IntelliJ refresh làm mất file)
            String uploadDFir="C:/Users/MSI VN/OneDrive - Ho Chi Minh city University of Food Industry/Ảnh/Ảnh thẻ/";
            File directory=new File(uploadDFir);
            if(!directory.exists())
                directory.mkdirs();

            // 2. Lấy đuôi file
            String originalFileName=file.getOriginalFilename();
            String extension=originalFileName.substring(originalFileName.lastIndexOf("."));

            // 3. Sinh tên file mới (tránh trùng)
            String newFileName= UUID.randomUUID() + extension;

            // 4. Lưu file
            File dest= new File(directory, newFileName);
            file.transferTo(dest);

            // 4. Trả về tên file để lưu vào Database cột IMAGE
            return newFileName;
        }catch (IOException e)
        {
            throw new RuntimeException("Lỗi lưu file:" + e.getMessage());
        }
    }
}
