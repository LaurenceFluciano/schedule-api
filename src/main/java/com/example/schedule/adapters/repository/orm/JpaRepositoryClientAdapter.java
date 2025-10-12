package com.example.schedule.adapters.repository.orm;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import com.example.schedule.adapters.dtos.ClientPersistenceDto;
import com.example.schedule.adapters.model.Client;
import com.example.schedule.ports.repositories.IRepositoryClient;

@Repository
@Profile("jpa")
public class JpaRepositoryClientAdapter implements IRepositoryClient {
    private final JpaRepositoryClient jpaRepository;

    public JpaRepositoryClientAdapter(JpaRepositoryClient jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public String create(ClientPersistenceDto client) {
        Client entity = new Client(client.name(), client.email(), client.phone());
        entity = jpaRepository.save(entity);
        return entity.getId().toString();
    }

    @Override
    public List<ClientPersistenceDto> find() { 
        Iterable<Client> iterable = jpaRepository.findAll();
        List<ClientPersistenceDto> clients = new ArrayList<>();

        for (Client client : iterable)
        {
            ClientPersistenceDto dto = ClientPersistenceDto.fromClient(client);
            clients.add(dto);
        }

        return clients;
    }

    @Override
    public ClientPersistenceDto findById(String id) {
        long idInt = Integer.parseInt(id);
        Optional<Client> clientModelOptional = jpaRepository.findById(idInt);
        if (clientModelOptional.isEmpty()) return null;
        Client clientModel = clientModelOptional.get();
        return ClientPersistenceDto.fromClient(clientModel);
    }
}