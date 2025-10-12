package com.example.schedule.adapters.repository.fake;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.schedule.adapters.dtos.SchedulePersistenceDto;
import com.example.schedule.app.dtos.schedule.ScheduleGetDto;
import com.example.schedule.ports.repositories.IRepositorySchedule;

@Repository
@Profile("test")
public class FakeRepositorySchedule implements IRepositorySchedule{
    private ArrayList<SchedulePersistenceDto> schedules = new ArrayList<SchedulePersistenceDto>();


    @Override
    public String create(SchedulePersistenceDto schedule) {
        String id = UUID.randomUUID().toString();
        this.schedules.add(new SchedulePersistenceDto(
                id, 
                schedule.clientId(),
                schedule.clientName(), 
                schedule.scheduleDateTimeStart(),
                schedule.scheduleDateTimeEnd(),
                schedule.service()
            ));
        return id;
    }

    @Override
    public ArrayList<SchedulePersistenceDto> find() {
        return this.schedules;
    }

    @Override
    public SchedulePersistenceDto findById(String id) {
        for (SchedulePersistenceDto schedule : this.schedules) {
            if (schedule.id().equals(id))
            {
                return schedule;
            }
        }
        return null;
    }

    @Override
    public List<ScheduleGetDto> findAllSchedulesWithClient() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAllSchedulesWithClient'");
    }
}
