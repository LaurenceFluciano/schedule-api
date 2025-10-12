package com.example.schedule.app.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.schedule.adapters.dtos.ClientPersistenceDto;
import com.example.schedule.adapters.dtos.SchedulePersistenceDto;
import com.example.schedule.app.dtos.schedule.ScheduleGetDto;
import com.example.schedule.app.dtos.schedule.ScheduleRegisterDto;
import com.example.schedule.app.services.errors.ClientNotFoundException;
import com.example.schedule.ports.repositories.IRepositoryClient;
import com.example.schedule.ports.repositories.IRepositorySchedule;

@Service
public class ScheduleService {
    private IRepositorySchedule repoSchedule;
    private IRepositoryClient repoClient;


    public ScheduleService(IRepositorySchedule repoSchedule, IRepositoryClient repoClient)
    {
        this.repoSchedule = repoSchedule;
        this.repoClient = repoClient;
    }

    public String create(ScheduleRegisterDto dto) throws Exception
    {
        ClientPersistenceDto client = this.repoClient.findById(dto.clientId());
        if (client == null) {
            throw new ClientNotFoundException("User not found");
        }
        String id = this.repoSchedule.create(new SchedulePersistenceDto(
            null, 
            client.id(),
            client.name(), 
            dto.scheduleDateTimeStart(), 
            dto.scheduleDateTimeEnd(),
            dto.service()
        ));
        return id;
    }

    public List<ScheduleGetDto> showAll() {
        return this.repoSchedule.findAllSchedulesWithClient();
    }
}
