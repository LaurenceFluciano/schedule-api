package com.example.schedule.adapters.repository.orm;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.schedule.adapters.dtos.SchedulePersistenceDto;
import com.example.schedule.adapters.model.Client;
import com.example.schedule.adapters.model.Schedule;
import com.example.schedule.app.dtos.schedule.ScheduleGetDto;
import com.example.schedule.ports.repositories.IRepositorySchedule;


@Repository
@Profile("jpa")
public class JpaRepositoryScheduleAdapter implements  IRepositorySchedule {
    private final JpaRepositorySchedule jpaRepository;
    private final JpaRepositoryClient clientRepository;

    public JpaRepositoryScheduleAdapter(JpaRepositorySchedule jpaRepository, JpaRepositoryClient clientRepository) {
        this.jpaRepository = jpaRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public String create(SchedulePersistenceDto schedule) {
        Client clientEntity = this.clientRepository.findById(Long.parseLong(schedule.clientId()))
                                .orElseThrow(() -> new RuntimeException("Client not found"));

        LocalDateTime endDateTime = schedule.scheduleDateTimeEnd().orElse(null);

        Schedule entity = new Schedule(
            clientEntity,
            schedule.scheduleDateTimeStart(),
            endDateTime
        );

        Schedule result = this.jpaRepository.save(entity);
        return result.getId().toString();
    }

    @Override
    public List<SchedulePersistenceDto> find() {
        Iterable<Schedule> iterable = jpaRepository.findAll();
        List<SchedulePersistenceDto> dtos = 
            StreamSupport.stream(iterable.spliterator(), false)
                .map(SchedulePersistenceDto::fromSchedule)
                .toList();
        return dtos;
    }

    @Override
    public SchedulePersistenceDto findById(String id) {
        long idInt = Integer.parseInt(id);
        Optional<Schedule> scheduleModelOptional = jpaRepository.findById(idInt);
        if (scheduleModelOptional.isEmpty()) return null;
        Schedule scheduleModel = scheduleModelOptional.get();
        return SchedulePersistenceDto.fromSchedule(scheduleModel);
    }  

    @Override
    public List<ScheduleGetDto> findAllSchedulesWithClient() {
        return jpaRepository.findAllSchedulesWithClient();
    }
}
