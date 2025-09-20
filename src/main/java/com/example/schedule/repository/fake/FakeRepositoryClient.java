package com.example.schedule.repository.fake;

import java.util.ArrayList;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.example.schedule.ports.dtos.ClientPersistenceDto;
import com.example.schedule.ports.repositories.IRepositoryClient;


@Repository
public class FakeRepositoryClient implements IRepositoryClient {
    private ArrayList<ClientPersistenceDto> clients = new ArrayList<ClientPersistenceDto>();

    @Override
    public String create(ClientPersistenceDto client) {
        String id = UUID.randomUUID().toString();
        this.clients.add(new ClientPersistenceDto(
            id, 
            client.email(), 
            client.name(), 
            client.phone()));
        return id;
    }

    @Override
    public ArrayList<ClientPersistenceDto> find() { 
        return this.clients;
    }

    @Override
    public ClientPersistenceDto findById(String id) {
        for (ClientPersistenceDto client : this.clients)
        {
            if (client.id().equals(id))
            {
                return client;
            }
        }
        return null;
    }
}
