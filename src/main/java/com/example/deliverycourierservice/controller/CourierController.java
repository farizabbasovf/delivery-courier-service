package com.example.deliverycourierservice.controller;

import com.example.deliverycourierservice.dto.CourierResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/couriers")
@RequiredArgsConstructor
public class CourierController {
    private final CourierService courierService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourierResponse createCourier(@Valid @RequestBody CreateCourierRequest request) {
        return courierService.createCourier(request);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<CourierResponse> getAllCouriers() {
        return courierService.getAllCouriers();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CourierResponse getCourier(@PathVariable String id) {
        return courierService.getCourier(id);
    }

    @GetMapping("/available")
    @ResponseStatus(HttpStatus.OK)
    public CourierResponse getAvailableCourier() {
        return courierService.getAvailableCourier();
    }
}
