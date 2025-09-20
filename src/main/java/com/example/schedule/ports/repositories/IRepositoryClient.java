package com.example.schedule.ports.repositories;

import java.util.List;

import com.example.schedule.ports.dtos.ClientPersistenceDto;

public interface IRepositoryClient {
    String create(ClientPersistenceDto client);
    ClientPersistenceDto findById(String id);
    List<ClientPersistenceDto> find();
}
