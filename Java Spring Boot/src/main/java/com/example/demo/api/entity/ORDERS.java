package com.example.demo.api.entity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.id.IdentifierGeneratorHelper;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ORDERS {
    @Id
    @Column(name = "MADATHANG")
    String MADATHANG;

    @ManyToOne
    @JoinColumn(name = "MAKH")
    KHACHHANG MAKH;

    BigDecimal TOTALPRICE;

    @Column(name = "CREATED_AT", insertable = false, updatable = false)
    Timestamp CREATED_AT;

    String STATUS;
}
