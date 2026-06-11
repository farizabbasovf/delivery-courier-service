package com.example.deliverycourierservice.mapper;

import com.example.deliverycourierservice.dto.CourierResponse;
import com.example.deliverycourierservice.dto.CreateCourierRequest;
import com.example.deliverycourierservice.entity.CourierEntity;
import com.example.deliverycourierservice.enums.CourierStatus;
import org.springframework.stereotype.Component;

@Component
public class CourierMapper {

    public CourierEntity toEntity(CreateCourierRequest request) {
       return CourierEntity.builder()
            .name(request.getName())
            .phone(request.getPhone())
            .email(request.getEmail())
            .status(CourierStatus.FREE)
            .build();
}

    public CourierResponse toResponse(CourierEntity courier) {
        return CourierResponse.builder()
                .id(courier.getId())
                .name(courier.getName())
                .phone(courier.getPhone())
                .email(courier.getEmail())
                .status(courier.getStatus())
                .createdAt(courier.getCreatedAt())
                .build();
    }
}
