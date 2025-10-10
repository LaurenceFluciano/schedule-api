package com.example.schedule.app.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.schedule.app.dtos.schedule.ScheduleGetDto;
import com.example.schedule.app.dtos.schedule.ScheduleRegisterDto;
import com.example.schedule.ports.dtos.ClientPersistenceDto;
import com.example.schedule.ports.dtos.SchedulePersistenceDto;
import com.example.schedule.ports.repositories.IRepositoryClient;
import com.example.schedule.ports.repositories.IRepositorySchedule;

@Service
public class ScheduleService {
    private IRepositorySchedule repoScheudle;
    private IRepositoryClient repoClient;


    public ScheduleService(IRepositorySchedule repoScheudle, IRepositoryClient repoClient)
    {
        this.repoScheudle = repoScheudle;
        this.repoClient = repoClient;
    }

    public String create(ScheduleRegisterDto dto)
    {
        return this.repoScheudle.create(new SchedulePersistenceDto(
            null,
            dto.clientId(),
            dto.scheduleDateTimeStart(),
            dto.scheduleDateTimeEnd(),
            dto.service())
        );
    }

    public List<ScheduleGetDto> showAll()
    {
        List<SchedulePersistenceDto> schedules = this.repoScheudle.find();
        List<ScheduleGetDto> result = new ArrayList<ScheduleGetDto>();

        // CAUTION N+1 problem
        for (SchedulePersistenceDto schedule : schedules)
        {
            ClientPersistenceDto client = this.repoClient.findById(schedule.clientId());
            if (client == null) continue;
            result.add(new ScheduleGetDto(
                schedule.id(),
                client.name(),
                client.email(),
                client.phone(),
                schedule.scheduleDateTimeStart(),
                schedule.scheduleDateTimeEnd(),
                schedule.service()
            ));

        }

        return result;
    }
}
