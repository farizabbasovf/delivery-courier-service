package com.example.deliverycourierservice.service;

import com.example.deliverycourierservice.dto.CourierResponse;
import com.example.deliverycourierservice.dto.CreateCourierRequest;
import com.example.deliverycourierservice.entity.CourierEntity;
import com.example.deliverycourierservice.enums.CourierStatus;
import com.example.deliverycourierservice.exception.CourierNotFoundException;
import com.example.deliverycourierservice.mapper.CourierMapper;
import com.example.deliverycourierservice.repository.CourierRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourierService {

    private final CourierRepository courierRepository;
    private final CourierMapper courierMapper;

    public CourierResponse createCourier(CreateCourierRequest request) {
        CourierEntity courier = courierMapper.toEntity(request);
        courierRepository.save(courier);
        log.info("Courier created: {}", courier.getId());
        return courierMapper.toResponse(courier);
    }

    public CourierResponse getAvailableCourier() {
        CourierEntity courier = courierRepository.findFirstByStatus(CourierStatus.FREE)
                .orElseThrow(() -> new RuntimeException("No courier available"));
        return courierMapper.toResponse(courier);
    }

    public CourierResponse getCourier(String id) {
        return courierMapper.toResponse(getOrThrow(id));
    }

    public List<CourierResponse> getAllCouriers() {
        return courierRepository
                .findAll()
                .stream()
                    .map(courierMapper::toResponse).toList();
    }

    public void markBusy(String courierId) {
        CourierEntity courier = getOrThrow(courierId);
        courier.setStatus(CourierStatus.BUSY);
        courierRepository.save(courier);
        log.info("Courier {} marked as BUSY", courierId);
    }

    public void markFree(String courierId) {
        CourierEntity courier = getOrThrow(courierId);
        courier.setStatus(CourierStatus.FREE);
        courierRepository.save(courier);
        log.info("Courier {} marked as FREE", courierId);
    }

    private CourierEntity getOrThrow(String id) {
        return courierRepository.findById(id)
                .orElseThrow(() -> new CourierNotFoundException(id));
    }
}
