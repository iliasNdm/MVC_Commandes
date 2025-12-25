package org.example.examen_jee.dao.repositories;
import org.example.examen_jee.dao.entities.Commande;
import org.example.examen_jee.dao.entities.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande,Long> {
    public List<Commande> findByClientId(Long clientId);
}
