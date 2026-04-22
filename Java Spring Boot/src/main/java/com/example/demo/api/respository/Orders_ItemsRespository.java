package com.example.demo.api.respository;

import com.example.demo.api.entity.ORDERS_ITEMS;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface Orders_ItemsRespository extends JpaRepository<ORDERS_ITEMS, String>{
    @Query("SELECT MAX(b.MACTDATHANG) FROM ORDERS_ITEMS b")
    String findMAX_MACTDATHANG();
    List<ORDERS_ITEMS> findAllByMACTDATHANGIn(List<String> MACTDATHANG);

    @Query("""
            SELECT o FROM ORDERS_ITEMS o WHERE
            (
            LOWER(o.MADATHANG.MADATHANG) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(o.MASACH.MASACH) LIKE LOWER(CONCAT('%', :keyword, '%'))
            )
            OR
            (
            LOWER(:keyword) LIKE 'ct%'
            AND LOWER(o.MACTDATHANG) LIKE LOWER(CONCAT('%', :keyword, '%'))
            )
            """)
    List<ORDERS_ITEMS> searchBykeyword(@Param("keyword") String keyword);


    @Query("SELECT oi FROM ORDERS_ITEMS oi " +
            "JOIN FETCH oi.MADATHANG o " +
            "JOIN FETCH oi.MASACH b " +
            "WHERE o.MAKH.MAKH =:makh")
    List<ORDERS_ITEMS> findHistoryByMakh(@Param("makh") String makh);

}
