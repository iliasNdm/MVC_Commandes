package org.example.examen_jee.dao.repositories;

import org.example.examen_jee.dao.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
