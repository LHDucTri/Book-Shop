package com.example.demo.api.respository;

import com.example.demo.api.entity.ORDERS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface OrdersRespository extends JpaRepository<ORDERS, String>{
    @Query("SELECT MAX(b.MADATHANG) FROM ORDERS b")
    String findmaxOrders();
    List<ORDERS> findAllByMADATHANGIn(List<String> MADATHANG);

    @Query("SELECT o FROM ORDERS o WHERE " +
            "LOWER(o.MADATHANG) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(o.MAKH.MAKH) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(o.STATUS) LIKE LOWER(CONCAT('%', :keyword, '%'))") // Thêm tìm kiếm theo trạng thái cho tiện
    List<ORDERS> searchByKeyword(@Param("keyword") String keyword);
}
