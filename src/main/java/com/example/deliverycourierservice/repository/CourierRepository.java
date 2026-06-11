package com.example.deliverycourierservice.repository;

import com.example.deliverycourierservice.entity.CourierEntity;
import com.example.deliverycourierservice.enums.CourierStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourierRepository extends JpaRepository<CourierEntity, String> {
    Optional<CourierEntity> findFirstByStatus(CourierStatus status);
}
