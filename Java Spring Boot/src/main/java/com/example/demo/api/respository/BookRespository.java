package com.example.demo.api.respository;

import com.example.demo.api.entity.BOOK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;


@Repository
public interface BookRespository extends JpaRepository<BOOK, String>{

    // 1. Lấy mã sách lớn nhất để tự động tăng mã (giữ nguyên của bạn)
    @Query("SELECT MAX(b.MASACH) FROM BOOK b")
    String findMaxMasach();

    // 2. Tìm danh sách sách theo mã (giữ nguyên của bạn)
    List<BOOK> findAllByMASACHIn(List<String> MASACH);

    // 3. HÀM TÌM KIẾM MỚI: Tìm theo từ khóa (Mã, Tiêu đề hoặc Tác giả)
    @Query("SELECT b FROM BOOK b WHERE " +
            "LOWER(b.MASACH) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(b.TITLE) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(b.AUTHOR) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<BOOK> searchByKeyword(@Param("keyword") String keyword);

}
