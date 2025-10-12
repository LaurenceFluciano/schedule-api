package com.example.schedule.app.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.schedule.app.dtos.schedule.ScheduleGetDto;
import com.example.schedule.app.dtos.schedule.ScheduleRegisterDto;
import com.example.schedule.app.services.ScheduleService;
import com.example.schedule.app.services.errors.ClientNotFoundException;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("v1/api/schedules/")
public class ScheduleController {
    private ScheduleService service;
    
    public ScheduleController(ScheduleService service)
    {
        this.service = service;
    }

    @GetMapping
    public List<ScheduleGetDto> getSchedules() 
    {
        return this.service.showAll();
    }

    @PostMapping
    public ResponseEntity<String> createSchedule(@RequestBody ScheduleRegisterDto body){
        try {
            String scheduleId = this.service.create(body);
            return ResponseEntity.ok(scheduleId);
        } catch (ClientNotFoundException ex) {
            return ResponseEntity.notFound().build();
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body("Erro inesperado: " + ex.getMessage());
        }
    }

    /*@PatchMapping("{id}")
    public String updateSchedule(
        @PathVariable(required =  true) String id,    
        @RequestBody String entity) 
    {
        return entity;
    }*/
    
}
