package com.patisserie.service;

import com.patisserie.model.Employe;
import com.patisserie.model.Ingredient;
import com.patisserie.model.LigneRecette;
import com.patisserie.model.LigneVente;
import com.patisserie.model.Production;
import com.patisserie.model.Produit;
import com.patisserie.model.RoleEmploye;
import com.patisserie.model.Vente;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PatisserieService {
 private final List<Produit> produits = new ArrayList<>();
 private final List<Ingredient> ingredients = new ArrayList<>();
 private final List<Employe> employes = new ArrayList<>();
 private final List<Vente> ventes = new ArrayList<>();
 private final List<Production> productions = new ArrayList<>();


       public PatisserieService() {
        initialiserCompteGerantParDefaut();
    }

    public void initialiserCompteGerantParDefaut() {
        if (employes.isEmpty()) {
            Employe administrateur = new Employe(
                    1,
                    "Administrateur",
                    "Admin",
                    "admin",
                    "admin",
                    RoleEmploye.GERANT
            );

            employes.add(administrateur);
        }
    }



    public void ajouterEmploye(Employe employe) {
        if (employe == null) {
            throw new IllegalArgumentException("L'employe ne peut pas etre null");
        }

        if (employe.getId() <= 0) {
            throw new IllegalArgumentException("L'identifiant de l'employe doit etre positif");
        }

        if (employe.getLogin() == null || employe.getLogin().isBlank()) {
            throw new IllegalArgumentException("Le login ne peut pas etre vide");
        }

        if (employe.getMotDePasse() == null || employe.getMotDePasse().isBlank()) {
            throw new IllegalArgumentException("Le mot de passe ne peut pas etre vide");
        }

        if (employe.getRole() == null) {
            throw new IllegalArgumentException("Le role de l'employe est obligatoire");
        }

        boolean identifiantUtilise = employes.stream()
                .anyMatch(existant -> existant.getId() == employe.getId());

        if (identifiantUtilise) {
            throw new IllegalArgumentException(
                    "Un employe utilise deja l'identifiant " + employe.getId());
        }

        if (!loginEstUnique(employe.getLogin())) {
            throw new IllegalArgumentException(
                    "Le login " + employe.getLogin() + " est deja utilise");
        }

        employes.add(employe);
    }


    public List<Employe> listerEmployes() {
        return List.copyOf(employes);
    }

    public Employe rechercherEmployeParId(int id) {
        return employes.stream()
                .filter(employe -> employe.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Aucun employe trouve avec l'identifiant " + id));
    }




public boolean loginEstUnique (String login) {
    if (login == null || login.isBlank()){
        throw new IllegalArgumentException("le login ne peut pas etre vide");
    }
    return employes.stream()
                .noneMatch(employe -> Objects.equals(employe.getLogin(), login));
    }







public Employe connecterEmploye(String login, String motDePasse){
        
    if (login == null || login.isBlank()){
        throw new IllegalArgumentException("Le login ne peut pas etre vide");
    }
    if (motDePasse == null || motDePasse.isBlank()){
        throw new IllegalArgumentException("Le mot de passe ne peut pas etre vide");
    }

    return employes.stream()
                .filter(employe -> employe.authentifier(login, motDePasse))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Login ou mot de passe incorrect"));


}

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




    public void ajouterIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            throw new IllegalArgumentException("L'ingredient ne peut pas etre null");
        }

        if (ingredient.getId() <= 0) {
            throw new IllegalArgumentException("L'identifiant de l'ingredient doit etre positif");
        }

        boolean identifiantUtilise = ingredients.stream()
                .anyMatch(existant -> existant.getId() == ingredient.getId());

        if (identifiantUtilise) {
            throw new IllegalArgumentException(
                    "Un ingredient utilise deja l'identifiant " + ingredient.getId());
        }

        ingredients.add(ingredient);
    }


    public List<Ingredient> listerIngredients() {
        return List.copyOf(ingredients);
    }

    public Ingredient rechercherIngredientParId(int id) {
        return ingredients.stream()
                .filter(ingredient -> ingredient.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Aucun ingredient trouve avec l'identifiant " + id));
    }





    public void modifierStockProduit(int idProduit, int nouvelleQuantite) {
        Produit produit = rechercherProduitParId(idProduit);

        if (nouvelleQuantite < 0) {
            throw new IllegalArgumentException(
                    "La quantite en stock ne peut pas etre negative");
        }

        produit.setQuantiteStock(nouvelleQuantite);
    }

    public void modifierStockIngredient(int idIngredient, double nouvelleQuantite) {
        Ingredient ingredient = rechercherIngredientParId(idIngredient);

        if (nouvelleQuantite < 0) {
            throw new IllegalArgumentException(
                    "La quantite en stock ne peut pas etre negative");
        }

        ingredient.setQuantiteStock(nouvelleQuantite);
    }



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
    

    public Production enregistrerProduction(Employe employe, Produit produit, 
        int quantiteProduite) {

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


    private int nextVenteId(){

        return ventes.stream()
                .mapToInt(Vente::getId)
                .max()
                .orElse(0) + 1;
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

