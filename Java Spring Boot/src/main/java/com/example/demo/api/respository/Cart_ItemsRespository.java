package com.example.demo.api.respository;

import com.example.demo.api.entity.CART_ITEMS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;


@Repository
public interface Cart_ItemsRespository extends JpaRepository<CART_ITEMS, String>{

    @Query("SELECT MAX(b.MACTDONHANG) FROM CART_ITEMS b") String findMaxMACTDONHANG();
    List<CART_ITEMS> findAllByMACTDONHANGIn(List<String> MACTDONHANG);

    // Sửa lại Query để tránh lỗi nếu MADONHANG hoặc MASACH bị null trong DB
    @Query("SELECT c FROM CART_ITEMS c WHERE " +
            "(:madonhang IS NULL OR c.MADONHANG.MADONHANG = :madonhang) AND " +
            "(:masach IS NULL OR c.MASACH.MASACH = :masach)")
    Optional<CART_ITEMS> findByMaDHAndMaSach(@Param("madonhang") String madonhang, @Param("masach") String masach);
    @Query("""
            SELECT c FROM CART_ITEMS c WHERE
            (
            LOWER(c.MADONHANG.MADONHANG) LIKE LOWER(CONCAT('%', :keyword, '%'))OR
            LOWER(c.MASACH.MASACH) LIKE LOWER(CONCAT('%', :keyword, '%')) 
            )
            OR
            (
            LOWER(:keyword) LIKE 'ctd%'
            AND LOWER(c.MACTDONHANG) LIKE LOWER(CONCAT('%', :keyword, '%'))
            )
            """)
            List<CART_ITEMS> searchBykeyword(@Param("keyword") String keyword);

    List<CART_ITEMS>  findByMADONHANG_MADONHANG(String maDH);
    /* Optional<CART_ITEMS> findByMaDHAndMaSach(String madonhang, String masach);*/
}
