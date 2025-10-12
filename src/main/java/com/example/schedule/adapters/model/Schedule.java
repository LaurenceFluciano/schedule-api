package com.example.schedule.adapters.model;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id")
    private Client client;

    @Column(nullable = false)
    private LocalDateTime dateTimeStart;
    
    private LocalDateTime dateTimeEnd;
    
    private String service;

    protected Schedule() {}
    
    public Schedule(Client client, LocalDateTime dateTimeStart, LocalDateTime dateTimeEnd) {
        this.client = client;
        this.dateTimeStart = dateTimeStart;
        this.dateTimeEnd = dateTimeEnd;
    }
    
    public Schedule(Client client, LocalDateTime dateTimeStart) {
        this.client = client;
        this.dateTimeStart = dateTimeStart;
    }


    public Client getClient() {
        return client;
    }

    public Long getId() {
        return this.id;
    }

    public LocalDateTime getStartDateTime() {
        return this.dateTimeStart;
    } 

    public LocalDateTime getEndDateTime() {
        return this.dateTimeEnd;
    }

    public String getService() {
        return this.service;
    }
}
