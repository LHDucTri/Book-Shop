package com.example.demo.api.entity;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
public class USER {
    @Id
    @Column(name = "MATK")
    String MATK;
    String USERNAME;
    String PASSWORD;
    String NAME;
    String EMAIL;

    @ManyToOne
    @JoinColumn(name = "MAKH")
    KHACHHANG MAKH;
    String ROLE;


    @Column(name = "CREATE_AT", insertable = false, updatable = false)
    Timestamp CREATE_AT;

    // insertable=false, updatable=false vì cột này được Database tự động tạo (DEFAULT CURRENT_TIMESTAMP)

}
