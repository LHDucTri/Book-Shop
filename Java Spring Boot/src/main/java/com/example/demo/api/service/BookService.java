package com.example.demo.api.service;

import com.example.demo.api.dto.request.BookCreationRequest;
import com.example.demo.api.entity.BOOK;
import com.example.demo.api.entity.CATEGORIES;
import com.example.demo.api.respository.BookRespository;
import com.example.demo.api.respository.CategoriesRespository;
import org.hibernate.sql.exec.spi.StandardEntityInstanceResolver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.List;
import java.lang.String;

@Service
public class BookService {

    //Moi private ke thua 1 respository
    @Autowired
    private BookRespository bookRespository;

    @Autowired
    private CategoriesRespository categoriesRespository;

    public BOOK createBook(BookCreationRequest request) {
        // 1. Tìm thể loại từ Database dựa trên mã gửi lên từ bookCreationRequest
        CATEGORIES categories = categoriesRespository.findById(request.getMATHELOAISACH())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thể loại sách với mã: " + request.getMATHELOAISACH()));

        BOOK book = new BOOK();

        // 2. Tự động tạo mã sách bằng cách lấy mã lớn nhất từ DB
        String maxMaSach = bookRespository.findMaxMasach();
        String nextMaSach = gernerateNextMasach(maxMaSach);

        //Match thong tin lai voi nha
        book.setMASACH(nextMaSach);
        book.setTITLE(request.getTITLE());
        book.setAUTHOR(request.getAUTHOR());
        book.setPRICE(request.getPRICE());
        book.setSTOCK(request.getSTOCK());
        book.setDESCRIPTION(request.getDESCRIPTION());
        book.setIMAGE(request.getIMAGE());
        book.setMATHELOAISACH(categories);

        return bookRespository.save(book);
    }

    /**
     * Logic xử lý chuỗi: MS001 -> MS002
     */

    // Xu ly chuoi them tu dong
    private String gernerateNextMasach(String maxMaSach) {
        if (maxMaSach == null || !maxMaSach.startsWith("MS")) {
            return "MS001"; // Nếu chưa có sách nào, bắt đầu từ MS001
        }
        try {
            // Cắt bỏ phần "MS", lấy phần số đằng sau
            int currentNumber = Integer.parseInt(maxMaSach.substring(2));
            int nextNumber = currentNumber + 1;

            //Format lại với tiền tố MS và 3 chữ số (ví dụ: MS005)
            return String.format("MS%03d", nextNumber);
        } catch (NumberFormatException e) {
            return "MS001";// Fallback nếu dữ liệu trong DB không đúng định dạng
        }
    }

    //1: Tim va hien thi tat ca sach ra
    public List<BOOK> getBook() {
        return bookRespository.findAll();
    }


//    //2: Tim nhieu sach va hien thi sach theo mong muon
//    public List<BOOK> getBook(List<String> bookId)
//    {
//        List<BOOK> book=bookRespository.findAllByMASACHIn(bookId);
//        if(book.isEmpty())
//        {
//            throw new RuntimeException("Không tìm thấy User nào trong danh sách cung cấp");
//        }
//        return book;
//    }


    // Tìm kiếm sách theo từ khóa linh hoạt
    public List<BOOK> searchBook(String keyword) {
        List<BOOK> books = bookRespository.searchByKeyword(keyword);

        if (books.isEmpty()) {
            throw new RuntimeException("Không tìm thấy");
        }
        return books;
    }

    // Hàm 3: Tìm 1 cuốn Sách duy nhất (Dùng cho hàm updateBook)
    public BOOK getOneBook(String bookId) {
        return bookRespository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy cuốn sách này"));
    }

    // Cap nhat
    public BOOK updateBook(String bookId, BookCreationRequest request) {
        // 1. Tìm thể loại từ Database
        CATEGORIES categories = categoriesRespository.findById(request.getMATHELOAISACH())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thể loại sách với mã:" + request.getMATHELOAISACH()));

        BOOK book = getOneBook(bookId);
        book.setTITLE(request.getTITLE());
        book.setAUTHOR(request.getAUTHOR());
        book.setPRICE(request.getPRICE());
        book.setSTOCK(request.getSTOCK());
        book.setDESCRIPTION(request.getDESCRIPTION());
        book.setIMAGE(request.getIMAGE());
        book.setTITLE(request.getTITLE());
        book.setMATHELOAISACH(categories);

        return bookRespository.save(book);

    }

    // Xoa
    public void deleteBook(String bookId) {
        // 1. Kiểm tra xem sách có tồn tại không trước khi xóa
        if (!bookRespository.existsById(bookId)) {
            throw new RuntimeException("Không tìm thấy sách với ID:" + bookId);
        }
        // 2. Nếu tồn tại thì mới thực hiện xóa
        bookRespository.deleteById(bookId);
    }
}
