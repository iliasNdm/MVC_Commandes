package org.example.examen_jee.dao.entities;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LigneCommande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int quantiteCommandee;
    @ManyToOne
    private Commande commande;
    @ManyToOne
    private Produit produit;
}

