package com.example.schedule.ports.dtos;

public record ClientPersistenceDto(
    String id,    
    String email,
    String name,
    String phone
) { }