package com.example.schedule.adapters.repository.orm;

import org.springframework.data.repository.CrudRepository;

import com.example.schedule.adapters.model.Client;

public interface JpaRepositoryClient extends CrudRepository<Client, Long> {}
