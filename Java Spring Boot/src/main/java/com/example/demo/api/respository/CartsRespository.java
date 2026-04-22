package com.example.demo.api.respository;

import com.example.demo.api.entity.CARTS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.JpqlQueryBuilder;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CartsRespository extends JpaRepository<CARTS, String>{

    List<CARTS> findByMAKH_MAKH(String makh);

    @Query("SELECT MAX(b.MADONHANG) FROM CARTS b")
    String findMaxMaDH();
    List<CARTS> findAllByMADONHANGIn(List<String> MADONHANG);


    @Query("SELECT c FROM CARTS c WHERE " +
    "LOWER(c.MADONHANG) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
    "LOWER(c.MAKH.MAKH) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<CARTS> searByKeyword(@Param("keyword") String keyword);
}
