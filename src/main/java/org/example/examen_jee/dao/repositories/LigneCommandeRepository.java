package org.example.examen_jee.dao.repositories;

import org.example.examen_jee.dao.entities.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Long> {
}
