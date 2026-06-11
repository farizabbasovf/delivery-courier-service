package com.example.deliverycourierservice.exception;

public class CourierNotFoundException extends RuntimeException{
    public CourierNotFoundException(String id) {
        super("Courier not found with id: " + id);
    }
}
