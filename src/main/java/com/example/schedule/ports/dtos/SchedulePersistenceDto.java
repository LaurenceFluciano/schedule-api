package com.example.schedule.ports.dtos;

import java.time.LocalDateTime;

public record SchedulePersistenceDto(
    String id,
    String client_id,
    LocalDateTime scheduleDateTimeStart,
    LocalDateTime scheduleDateTimeEnd,
    String service
) { }