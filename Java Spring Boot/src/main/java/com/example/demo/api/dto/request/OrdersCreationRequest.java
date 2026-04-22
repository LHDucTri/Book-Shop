package com.example.demo.api.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OrdersCreationRequest {
    String MADATHANG;
    String MAKH;
    BigDecimal TOTALPRICE;
    String STATUS;

    List<Orders_ItemCreationRequest> ordersItemRequests;
}
