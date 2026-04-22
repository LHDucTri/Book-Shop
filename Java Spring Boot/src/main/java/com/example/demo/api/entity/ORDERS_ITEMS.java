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
public class ORDERS_ITEMS {
    @Id
    @Column(name = "MACTDATHANG")
    String MACTDATHANG;

    @ManyToOne
    @JoinColumn(name = "MADATHANG")
    ORDERS MADATHANG;

    @ManyToOne
    @JoinColumn(name = "MASACH")
    BOOK MASACH;

    Integer QUANTITY;

    BigDecimal UNIT_PRICE;


    // insertable=false, updatable=false vì cột này được Database tự động tạo (DEFAULT CURRENT_TIMESTAMP)

}
