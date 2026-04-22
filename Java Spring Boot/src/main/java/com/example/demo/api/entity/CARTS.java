package com.example.demo.api.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CARTS {
    @Id
    @Column(name = "MADONHANG")
    String MADONHANG;

    @ManyToOne
    @JoinColumn(name = "MAKH")
    KHACHHANG MAKH;

    @Column(name = "CREATE_AT", insertable = false, updatable = false)
    Timestamp CREATE_AT;

    // insertable=false, updatable=false vì cột này được Database tự động tạo (DEFAULT CURRENT_TIMESTAMP)

}
