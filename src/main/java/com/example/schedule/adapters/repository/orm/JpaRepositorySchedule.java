package com.example.schedule.adapters.repository.orm;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.schedule.adapters.model.Schedule;
import com.example.schedule.app.dtos.schedule.ScheduleGetDto;

public interface JpaRepositorySchedule extends CrudRepository<Schedule, Long> {
    @Query("""
    SELECT new com.example.schedule.app.dtos.schedule.ScheduleGetDto(
            s.id,
            c.name,
            c.email,
            c.phone,
            s.dateTimeStart,
            s.dateTimeEnd,
            s.service
        )
        FROM Schedule s
        JOIN s.client c
    """)
    List<ScheduleGetDto> findAllSchedulesWithClient();
}
