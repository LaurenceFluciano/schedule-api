package com.example.schedule.ports.repositories;

import java.util.List;

import com.example.schedule.adapters.dtos.ClientPersistenceDto;

public interface IRepositoryClient {
    String create(ClientPersistenceDto client);
    ClientPersistenceDto findById(String id);
    List<ClientPersistenceDto> find();
}
