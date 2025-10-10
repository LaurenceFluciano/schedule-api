package com.example.schedule.app.dtos.client;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ClientPatchDto(
    String clientId,
    String phone,
    String name,
    String email 
) { }
