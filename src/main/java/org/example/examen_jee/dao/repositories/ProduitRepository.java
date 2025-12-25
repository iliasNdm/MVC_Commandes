package org.example.examen_jee.dao.repositories;
import org.example.examen_jee.dao.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProduitRepository extends JpaRepository<Produit,Long> {

}
