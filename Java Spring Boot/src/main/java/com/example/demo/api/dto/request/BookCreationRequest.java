package com.example.demo.api.dto.request;


import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)

public class BookCreationRequest {
    String MASACH;
    String TITLE;
    String AUTHOR;
    String IMAGE;
    BigDecimal PRICE;
    Integer STOCK;
    String DESCRIPTION;
    String MATHELOAISACH;
}
