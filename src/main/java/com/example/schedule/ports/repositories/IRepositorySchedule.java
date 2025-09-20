package com.example.schedule.ports.repositories;

import java.util.List;

import com.example.schedule.ports.dtos.SchedulePersistenceDto;

public interface IRepositorySchedule {
    String create(SchedulePersistenceDto schedule);
    SchedulePersistenceDto findById(String id);
    List<SchedulePersistenceDto> find();
}
