package com.example.schedule.dtos.schedule;

import java.time.LocalDateTime;

public record ScheduleRegisterDto(
    String client_id,
    LocalDateTime scheduleDateTimeStart,
    LocalDateTime scheduleDateTimeEnd,
    String service
) { }
