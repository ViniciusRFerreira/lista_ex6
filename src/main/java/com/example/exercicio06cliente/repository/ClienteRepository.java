package com.example.exercicio06cliente.repository;

import com.example.exercicio06cliente.model.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteModel, Long> {
}


