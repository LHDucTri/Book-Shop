package com.example.demo.api.dto.request;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)

public class KhachHangCreationRequest {
    String MASACH;
    String FULLNAME;
    String EMAIL;
    String PHONE;
    String ADDRESS;
}
