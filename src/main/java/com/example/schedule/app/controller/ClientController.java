package com.example.schedule.app.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.schedule.app.dtos.client.ClientGetDto;
import com.example.schedule.app.dtos.client.ClientRegisterDto;
import com.example.schedule.app.services.ClientService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("v1/api/client")
public class ClientController {
    private ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @PostMapping
    public String resgisterClient(@RequestBody(required = true) ClientRegisterDto entity) 
    {
        return service.register(entity);
    }

    @GetMapping
    public List<ClientGetDto> getClients() 
    {
        return service.showAll();
    }
    
    @GetMapping("/{id}")
    public ClientGetDto getClientById(
        @PathVariable(required = true) String id
    ) 
    {
        return this.service.showOneById(id);
    }
    
}
