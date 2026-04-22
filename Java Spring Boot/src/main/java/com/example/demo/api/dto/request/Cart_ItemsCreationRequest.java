package com.example.demo.api.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level= AccessLevel.PRIVATE)
public class Cart_ItemsCreationRequest {
    String MACTDONHANG;
    String MADONHANG;
    String MASACH;
    Integer QUANTITY;
}
