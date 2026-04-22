package com.example.demo.api.respository;

import com.example.demo.api.entity.CATEGORIES;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CategoriesRespository extends JpaRepository<CATEGORIES, String>{
    @Query("SELECT MAX (b.MATHELOAISACH) FROM CATEGORIES b")
    String findMaxMTL();
    List<CATEGORIES> findAllByMATHELOAISACHIn(List<String> MATHELOAISACH);

    @Query("""
            SELECT c FROM CATEGORIES c WHERE
            (
            LOWER(c.MATHELOAISACH) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
            LOWER(c.NAME) LIKE LOWER(CONCAT('%', :keyword, '%'))
            )
            """)
    List<CATEGORIES> searchBykeyword(@Param("keyword") String keyword);


}
