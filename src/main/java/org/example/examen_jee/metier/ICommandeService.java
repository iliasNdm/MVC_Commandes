package org.example.examen_jee.metier;

import org.example.examen_jee.dao.entities.Commande;
import org.example.examen_jee.dao.entities.LigneCommande;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ICommandeService {
    void updateStockProduit(Long produitId, int quantityChange);
    Commande passerCommande(Long clientId, List<LigneCommande> lignesCommande);
    List<Commande> getCommandesByClient(Long clientId);
}
