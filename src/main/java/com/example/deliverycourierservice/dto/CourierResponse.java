package com.example.deliverycourierservice.dto;

import com.example.deliverycourierservice.enums.CourierStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CourierResponse {
    private String id;
    private String name;
    private String phone;
    private String email;
    private CourierStatus status;
    private LocalDateTime createdAt;

}
