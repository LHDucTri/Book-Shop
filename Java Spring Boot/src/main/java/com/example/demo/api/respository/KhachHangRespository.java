package com.example.demo.api.respository;

import com.example.demo.api.entity.KHACHHANG;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface KhachHangRespository extends JpaRepository<KHACHHANG, String>{
    @Query("SELECT MAX(b.MAKH) FROM KHACHHANG b")
    String findMaxMaKH();
    List<KHACHHANG> findAllByMAKHIn(List<String> MAKH);

    @Query("SELECT b FROM KHACHHANG b WHERE " + // Thêm khoảng trắng sau WHERE
            "LOWER(b.MAKH) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " + // Thêm khoảng trắng sau OR
            "LOWER(b.FULLNAME) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " + // Xóa khoảng trắng sau LOWER
            "LOWER(b.PHONE) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<KHACHHANG> searchByKeyword(@Param("keyword") String keyword);
}


