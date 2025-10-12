package com.example.schedule.adapters.dtos;

import com.example.schedule.adapters.model.Client;

public record ClientPersistenceDto(
    String id,    
    String email,
    String name,
    String phone
) {
    public static ClientPersistenceDto fromClient(Client clientModel) {
        return new ClientPersistenceDto(
            clientModel.getId().toString(),
            clientModel.getEmail().orElse(null),
            clientModel.getName(),
            clientModel.getPhone().orElse(null)
        );
    }
}