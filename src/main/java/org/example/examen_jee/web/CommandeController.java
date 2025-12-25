package org.example.examen_jee.web;
import org.springframework.ui.Model;
import org.example.examen_jee.dao.entities.LigneCommande;
import org.example.examen_jee.dao.entities.Produit;
import org.example.examen_jee.metier.CommandeServiceImpl;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import java.util.ArrayList;
import java.util.List;

@Controller
public class CommandeController {
    private CommandeServiceImpl commandeService;
    @PostMapping("/commandes/nouvelle")
    public String passerCommande(@RequestParam Long clientId,
                                   @RequestParam("produitIds") List<Long> produitIds,
                                   @RequestParam("quantites") List<Integer> quantites) {

        List<LigneCommande> lignes = new ArrayList<>();
        for (int i = 0; i < produitIds.size(); i++) {
            LigneCommande lc = new LigneCommande();
            Produit p = new Produit();
            p.setId(produitIds.get(i));
            lc.setProduit(p);
            lc.setQuantiteCommandee(quantites.get(i));
            lignes.add(lc);
        }

        commandeService.passerCommande(clientId, lignes);
        return "redirect:/client/" + clientId + "/commandes";
    }

    @GetMapping("/client/{clientId}/commandes")
    public String commandesClient(@PathVariable Long clientId, Model model) {
        model.addAttribute("commandes", commandeService.getCommandesByClient(clientId));
        return "commandes";
    }
}
