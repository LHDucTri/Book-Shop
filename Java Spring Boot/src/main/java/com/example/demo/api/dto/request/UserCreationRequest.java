package com.example.demo.api.dto.request;


import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreationRequest {
    String MATK;
    String USERNAME;
    String EMAIL;
    String PASSWORD;
    String NAME;
    String MAKH;
    String ROLE;
}
