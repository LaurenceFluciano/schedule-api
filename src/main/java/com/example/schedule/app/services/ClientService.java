package com.example.schedule.app.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.schedule.adapters.dtos.ClientPersistenceDto;
import com.example.schedule.app.dtos.client.ClientGetDto;
import com.example.schedule.app.dtos.client.ClientRegisterDto;
import com.example.schedule.ports.repositories.IRepositoryClient;

@Service
public class ClientService {
    private IRepositoryClient repo;

    public ClientService(IRepositoryClient repo)
    {
        this.repo = repo;
    }


    public String register(ClientRegisterDto dto)
    {
        if (dto.name() == null) throw new IllegalArgumentException("Client name is not defined.");
        if (dto.email() == null && dto.phone() == null) throw new IllegalArgumentException("Email or phone must be defined.");

        return this.repo.create(
            new ClientPersistenceDto(
                null, 
                dto.email(),
                dto.name(),
                dto.phone()));
    }

    public List<ClientGetDto> showAll()
    {
        List<ClientPersistenceDto> clients = this.repo.find();
        List<ClientGetDto> response = new ArrayList<ClientGetDto>();

        for (ClientPersistenceDto client : clients)
        {
            response.add(
                new ClientGetDto(
                    client.id(),
                    client.name(),
                    client.email(),
                    client.phone())
            );
        }
        return response;
    }


    public ClientGetDto showOneById(String id)
    {
        ClientPersistenceDto client = this.repo.findById(id);

        if (client == null) throw new IllegalArgumentException("User not found");

        return new ClientGetDto(
            client.id(),
            client.name(),
            client.email(),
            client.phone());
    }

}
