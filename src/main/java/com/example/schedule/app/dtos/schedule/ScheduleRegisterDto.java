package com.example.schedule.app.dtos.schedule;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ScheduleRegisterDto(
    String clientId,
    LocalDateTime scheduleDateTimeStart,
    LocalDateTime scheduleDateTimeEnd,
    String service
) { }
