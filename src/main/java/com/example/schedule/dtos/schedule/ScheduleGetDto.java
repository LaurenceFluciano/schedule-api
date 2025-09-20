package com.example.schedule.dtos.schedule;

import java.time.LocalDateTime;

public record ScheduleGetDto(
    String scheduleId,
    String name,
    String email,
    String phone,
    LocalDateTime scheduleDateTimeStart,
    LocalDateTime scheduleDateTimeEnd,
    String service
) {}
