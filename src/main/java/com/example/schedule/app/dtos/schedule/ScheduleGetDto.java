package com.example.schedule.app.dtos.schedule;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ScheduleGetDto {
    private String scheduleId;
    private String name;
    private String email;
    private String phone;
    private LocalDateTime scheduleDateTimeStart;
    private LocalDateTime scheduleDateTimeEnd;
    private String service;

    public ScheduleGetDto(Long scheduleId, String name, String email, String phone,
                          LocalDateTime scheduleDateTimeStart, LocalDateTime scheduleDateTimeEnd,
                          String service) {
        this.scheduleId = String.valueOf(scheduleId);
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.scheduleDateTimeStart = scheduleDateTimeStart;
        this.scheduleDateTimeEnd = scheduleDateTimeEnd;
        this.service = service;
    }

    public String getScheduleId() { return scheduleId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public LocalDateTime getScheduleDateTimeStart() { return scheduleDateTimeStart; }
    public LocalDateTime getScheduleDateTimeEnd() { return scheduleDateTimeEnd; }
    public String getService() { return service; }
}