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
public class CART_ITEMS {
    @Id
    @Column(name = "MACTDONHANG")
    String MACTDONHANG;

    Integer QUANTITY;

    @ManyToOne
    @JoinColumn (name ="MADONHANG")
    CARTS MADONHANG;

    @ManyToOne
    @JoinColumn (name ="MASACH")
    BOOK MASACH;


}
