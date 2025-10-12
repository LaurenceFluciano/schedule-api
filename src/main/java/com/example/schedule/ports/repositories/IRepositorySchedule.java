package com.example.schedule.ports.repositories;

import java.util.List;

import com.example.schedule.adapters.dtos.SchedulePersistenceDto;
import com.example.schedule.app.dtos.schedule.ScheduleGetDto;

public interface IRepositorySchedule {
    String create(SchedulePersistenceDto schedule);
    SchedulePersistenceDto findById(String id);
    List<SchedulePersistenceDto> find();
     List<ScheduleGetDto> findAllSchedulesWithClient();
}
