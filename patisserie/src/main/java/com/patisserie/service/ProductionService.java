package main.java.com.patisserie.service;

import com.patisserie.model.Employe;
import com.patisserie.model.Ingredient;
import com.patisserie.model.LigneRecette;
import com.patisserie.model.Production;
import com.patisserie.model.Produit;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProductionService {
    private final List<Production> productions = new ArrayList<>();

    public Production enregistrerProduction(Employe employe, Produit produit, int quantiteProduite) {
        if (employe == null) {
            throw new IllegalArgumentException("L'employe est obligatoire");
        }

        if (!employe.peutProduire()) {
            throw new IllegalArgumentException(
                    "Cet employe n'a pas le droit d'effectuer une production");
        }

        if (produit == null) {
            throw new IllegalArgumentException("Le produit est obligatoire");
        }

        if (quantiteProduite <= 0) {
            throw new IllegalArgumentException(
                    "La quantite produite doit etre positive");
        }

        if (produit.getRecette() == null || produit.getRecette().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le produit " + produit.getNom() + " n'a aucune recette");
        }

        verifierIngredientsPourProduction(produit, quantiteProduite);
        modifierStocksApresProduction(produit, quantiteProduite);

        Production production = new Production(
                nextProductionId(),
                LocalDateTime.now(),
                quantiteProduite,
                produit,
                employe
        );

        productions.add(production);
        return production;
    }

    private void verifierIngredientsPourProduction(Produit produit, int quantiteProduite) {
        Map<Ingredient, Double> besoinsParIngredient = new LinkedHashMap<>();

        for (LigneRecette ligne : produit.getRecette()) {
            if (ligne == null) {
                throw new IllegalArgumentException("Une ligne de recette est invalide");
            }

            Ingredient ingredient = ligne.getIngredient();

            if (ingredient == null) {
                throw new IllegalArgumentException(
                        "Une ligne de recette ne contient aucun ingredient");
            }

            double quantiteNecessaire = ligne.getQuantiteNecessaire() * quantiteProduite;
            besoinsParIngredient.merge(ingredient, quantiteNecessaire, Double::sum);
        }

        for (Map.Entry<Ingredient, Double> a : besoinsParIngredient.entrySet()) {
            Ingredient ingredient = a.getKey();
            double quantiteTotale = a.getValue();

            if (!ingredient.stockSuffisant(quantiteTotale)) {
                throw new IllegalArgumentException(
                        "Stock insuffisant pour " + ingredient.getNom()
                        + ". Quantite necessaire : " + quantiteTotale
                        + " " + ingredient.getUnite());
            }
        }
    }

    private void modifierStocksApresProduction(Produit produit, int quantiteProduite) {
        for (LigneRecette ligne : produit.getRecette()) {
            double quantiteNecessaire =
                    ligne.getQuantiteNecessaire() * quantiteProduite;

            ligne.getIngredient().retirerDuStock(quantiteNecessaire);
        }

        produit.ajouterAuStock(quantiteProduite);
    }

    private int nextProductionId() {
        return productions.stream()
                .mapToInt(Production::getId)
                .max()
                .orElse(0) + 1;
    }

    public List<Production> listerProductions() {
        return List.copyOf(productions);
    }
}
