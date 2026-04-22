package com.example.demo.api.entity;
import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.sql.Timestamp;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class KHACHHANG {
    @Id
    @Column(name = "MAKH")
    String MAKH;
    String FULLNAME;
    String EMAIL;
    String PHONE;
    String ADDRESS;


    // Ánh xạ tới cột CREATED_AT trong SQL
    // @Temporal hoặc @CreationTimestamp có thể được sử dụng tùy thuộc vào yêu cầu của bạn
    @Column(name = "CREATED_AT", insertable = false, updatable = false)
    Timestamp createdAt;

}


