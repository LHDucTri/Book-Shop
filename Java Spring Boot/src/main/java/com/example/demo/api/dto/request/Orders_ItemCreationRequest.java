package com.example.demo.api.dto.request;

import com.example.demo.api.entity.ORDERS;
import com.example.demo.api.entity.ORDERS_ITEMS;
import com.example.demo.api.respository.BookRespository;
import com.example.demo.api.respository.OrdersRespository;
import com.example.demo.api.respository.Orders_ItemsRespository;
import lombok.*;
import lombok.experimental.FieldDefaults;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Autowired;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Orders_ItemCreationRequest {
    @JsonProperty("MACTDATHANG")
    String MACTDATHANG;
    String MADATHANG;
    String MASACH;
    Integer QUANTITY;
    BigDecimal UNIT_PRICE;


 }
