package com.example.schedule.adapters.dtos;

import java.time.LocalDateTime;
import java.util.Optional;

import com.example.schedule.adapters.model.Schedule;

public record SchedulePersistenceDto(
    String id,
    String clientId,
    String clientName,
    LocalDateTime scheduleDateTimeStart,
    Optional<LocalDateTime> scheduleDateTimeEnd,
    String service
) {
    public static SchedulePersistenceDto fromSchedule(Schedule scheduleModel) {
        return new SchedulePersistenceDto(
            scheduleModel.getId().toString(),
            scheduleModel.getClient().getId().toString(),
            scheduleModel.getClient().getName(),
            scheduleModel.getStartDateTime(),
            Optional.ofNullable(scheduleModel.getEndDateTime()),
            scheduleModel.getService()
        );
    }
}