package main.java.com.patisserie.service;

import com.patisserie.model.Employe;
import com.patisserie.model.LigneVente;
import com.patisserie.model.Produit;
import com.patisserie.model.Vente;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class VenteService {
    private final List<Vente> ventes = new ArrayList<>();

    public Vente enregistrerVente(Employe employe, Vente vente) {
        if (employe == null) {
            throw new IllegalArgumentException("L'employe est obligatoire");
        }

        if (!employe.peutVendre()) {
            throw new IllegalArgumentException(
                    "Cet employe n'a pas le droit d'enregistrer une vente");
        }

        if (vente == null) {
            throw new IllegalArgumentException("La vente ne peut pas etre null");
        }

        if (vente.getLignes() == null || vente.getLignes().isEmpty()) {
            throw new IllegalArgumentException(
                    "La vente doit contenir au moins une ligne");
        }

        verifierStocksPourVente(vente);
        modifierStocksApresVente(vente);

        vente.setId(nextVenteId());
        vente.setCaissier(employe);

        if (vente.getDate() == null) {
            vente.setDate(LocalDateTime.now());
        }

        ventes.add(vente);
        return vente;
    }

    private void verifierStocksPourVente(Vente vente) {
        Map<Produit, Integer>  quantitesParProduit = new LinkedHashMap<>();

        for (LigneVente ligne : vente.getLignes()) {
            if (ligne == null) {
                throw new IllegalArgumentException("Une ligne de vente est invalide");
            }

            if (ligne.getProduit() == null) {
                throw new IllegalArgumentException("Le produit d'une ligne est obligatoire");
            }

            if (ligne.getQuantite() <= 0) {
                throw new IllegalArgumentException(
                        "La quantite vendue doit etre positive");
            }
            //La méthode merge() permet d'ajouter une valeur à une clé dans une Map.
            quantitesParProduit.merge(ligne.getProduit(), ligne.getQuantite(), Integer::sum);
        }

        for (Map.Entry<Produit, Integer> a : quantitesParProduit.entrySet()) {
            Produit produit = a.getKey();
            int quantiteTotale = a.getValue();

            if (!produit.peutVendre(quantiteTotale)) {
                throw new IllegalArgumentException(
                        "Stock insuffisant pour " + produit.getNom()
                        + ". Stock disponible : " + produit.getQuantiteStock()
                        + ", quantite demandee : " + quantiteTotale);
            }
        }
    }

    private void modifierStocksApresVente(Vente vente) {
        for (LigneVente ligne : vente.getLignes()) {
            ligne.getProduit().retirerDuStock(ligne.getQuantite());
        }
    }

    public List<Vente> listerVentes() {
        return List.copyOf(ventes);
    }

    private int nextVenteId() {
        return ventes.stream()
                .mapToInt(Vente::getId)
                .max()
                .orElse(0) + 1;
    }
}
