package main.java.com.patisserie.service;

import com.patisserie.model.Produit;

import java.util.ArrayList;
import java.util.List;

public class ProduitService {
    private final List<Produit> produits = new ArrayList<>();

    public void ajouterProduit(Produit produit) {
        if (produit == null) {
            throw new IllegalArgumentException("Le produit ne peut pas etre null");
        }

        if (produit.getId() <= 0) {
            throw new IllegalArgumentException("L'identifiant du produit doit etre positif");
        }

        boolean identifiantUtilise = produits.stream()
                .anyMatch(existant -> existant.getId() == produit.getId());

        if (identifiantUtilise) {
            throw new IllegalArgumentException(
                    "Un produit utilise deja l'identifiant " + produit.getId());
        }

        produits.add(produit);
    }

    public List<Produit> listerProduits() {
        return List.copyOf(produits);
    }

    public Produit rechercherProduitParId(int id) {
        return produits.stream()
                .filter(produit -> produit.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                "Aucun produit trouve avec l'identifiant " + id));
    }

    public void modifierStockProduit(int idProduit, int nouvelleQuantite) {
        Produit produit = rechercherProduitParId(idProduit);

        if (nouvelleQuantite < 0) {
            throw new IllegalArgumentException(
                    "La quantite en stock ne peut pas etre negative");
        }

        produit.setQuantiteStock(nouvelleQuantite);
    }
}
