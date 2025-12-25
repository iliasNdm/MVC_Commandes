package org.example.examen_jee.dao.entities;

import jakarta.persistence.Entity;
import lombok.*;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;
    private String adresseLivraison;
    @OneToMany(mappedBy = "client")
    private List<Commande> commandes;
}