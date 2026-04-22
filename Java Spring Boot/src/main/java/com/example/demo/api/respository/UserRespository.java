package com.example.demo.api.respository;

import com.example.demo.api.entity.ORDERS_ITEMS;
import com.example.demo.api.entity.USER;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.servlet.tags.form.SelectTag;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRespository extends JpaRepository<USER, String>{

    @Query("SELECT MAX(b.MATK) FROM USER b")
    String findMaxUser();
    List<USER> findAllByMATKIn(List<String> MATK);

    Optional<USER> findByUSERNAME(String username);

    @Query("""
            SELECT u FROM USER u WHERE
            (
            LOWER(u.MAKH.MAKH) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(u.USERNAME) LIKE LOWER(CONCAT('%', :keyword, '%'))
            )
            OR
            (
            LOWER(:keyword) LIKE 'tk%'
            AND LOWER(u.MATK) LIKE LOWER(CONCAT('%', :keyword, '%'))
            )
            """)
            List<USER> searchBykeyword(@Param("keyword") String keyword);
}
