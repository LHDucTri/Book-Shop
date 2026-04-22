package com.example.demo.api.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BOOK {
    @Id
    @Column(name = "MASACH")
    String MASACH;
    String TITLE;
    String AUTHOR;
    String IMAGE;

    @ManyToOne
    @JoinColumn(name = "MATHELOAISACH")
    CATEGORIES MATHELOAISACH;
    BigDecimal PRICE;
    Integer STOCK;
    String DESCRIPTION;

    @Column(name = "CREATE_AT", insertable = false, updatable = false)
    Timestamp CREATE_AT;

    // insertable=false, updatable=false vì cột này được Database tự động tạo (DEFAULT CURRENT_TIMESTAMP)

}
