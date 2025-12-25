package org.example.examen_jee.metier;
import lombok.*;
import org.example.examen_jee.dao.entities.Client;
import org.example.examen_jee.dao.entities.LigneCommande;
import org.example.examen_jee.dao.entities.Produit;
import org.example.examen_jee.dao.entities.StatutCommande;
import org.example.examen_jee.dao.repositories.ClientRepository;
import org.example.examen_jee.dao.repositories.CommandeRepository;
import org.example.examen_jee.dao.repositories.LigneCommandeRepository;
import org.example.examen_jee.dao.repositories.ProduitRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import org.example.examen_jee.dao.entities.Commande;
@Service
public class CommandeServiceImpl implements ICommandeService{
    private ClientRepository clientRepository;
    private LigneCommandeRepository ligneCommandeRepository;
    private ProduitRepository produitRepository;
    private CommandeRepository commandeRepository;

    @Override
    public void updateStockProduit(Long produitId, int quantityChange) {
        Produit produit = produitRepository.findById(produitId).orElse(null);
        if (produit != null) {
            produit.setQuantite(produit.getQuantite() + quantityChange);
        }
        produitRepository.save(produit);
    }

    @Override
    public Commande passerCommande(Long clientId, List<LigneCommande> lignesCommande) {
        Client client = clientRepository.findById(clientId).orElse(null);
        Commande commande = new Commande();
        commande.setClient(client);
        commande.setStatus(StatutCommande.EN_ATTENTE);
        commande = commandeRepository.save(commande);

        List<LigneCommande> toutLesLignesCommandes = new ArrayList<>();

        for (LigneCommande lc : lignesCommande) {
            Long produitId = lc.getProduit().getId();
            Produit produit = produitRepository.findById(produitId).orElse(null);

            LigneCommande newLc = new LigneCommande();
            newLc.setCommande(commande);
            newLc.setProduit(produit);
            newLc.setQuantiteCommandee(lc.getQuantiteCommandee());
            newLc = ligneCommandeRepository.save(newLc);
            toutLesLignesCommandes.add(newLc);
        }

        commande.setLignes(toutLesLignesCommandes);
        return commande;
    }
    @Override
    public List<Commande> getCommandesByClient(Long clientId) {
        return commandeRepository.findByClientId(clientId);
    }


}




















