package com.example.demo.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
public class CATEGORIES {
    @Id
    @Column(name = "MATHELOAISACH")
    String MATHELOAISACH;
    String NAME;
    // insertable=false, updatable=false vì cột này được Database tự động tạo (DEFAULT CURRENT_TIMESTAMP)

}
