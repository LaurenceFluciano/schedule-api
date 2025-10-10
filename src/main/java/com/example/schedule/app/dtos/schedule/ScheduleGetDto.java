package com.example.schedule.app.dtos.schedule;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ScheduleGetDto(
    String scheduleId,
    String name,
    String email,
    String phone,
    LocalDateTime scheduleDateTimeStart,
    LocalDateTime scheduleDateTimeEnd,
    String service
) {}
