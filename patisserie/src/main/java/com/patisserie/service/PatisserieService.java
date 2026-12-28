package main.java.com.patisserie.service;

import com.patisserie.model.Employe;
import com.patisserie.model.Ingredient;
import com.patisserie.model.Production;
import com.patisserie.model.Produit;
import com.patisserie.model.Vente;

import java.util.List;

public class PatisserieService {
    private final EmployeService employeService = new EmployeService();
    private final ProduitService produitService = new ProduitService();
    private final IngredientService ingredientService = new IngredientService();
    private final VenteService venteService = new VenteService();
    private final ProductionService productionService = new ProductionService();

    public PatisserieService() {
        initialiserCompteGerantParDefaut();
    }

    public void initialiserCompteGerantParDefaut() {
        employeService.initialiserCompteGerantParDefaut();
    }

    public void ajouterEmploye(Employe employe) {
        employeService.ajouterEmploye(employe);
    }

    public List<Employe> listerEmployes() {
        return employeService.listerEmployes();
    }

    public Employe rechercherEmployeParId(int id) {
        return employeService.rechercherEmployeParId(id);
    }

    public boolean loginEstUnique(String login) {
        return employeService.loginEstUnique(login);
    }

    public Employe connecterEmploye(String login, String motDePasse) {
        return employeService.connecterEmploye(login, motDePasse);
    }

    public void ajouterProduit(Produit produit) {
        produitService.ajouterProduit(produit);
    }

    public List<Produit> listerProduits() {
        return produitService.listerProduits();
    }

    public Produit rechercherProduitParId(int id) {
        return produitService.rechercherProduitParId(id);
    }

    public void modifierStockProduit(int idProduit, int nouvelleQuantite) {
        produitService.modifierStockProduit(idProduit, nouvelleQuantite);
    }

    public void ajouterIngredient(Ingredient ingredient) {
        ingredientService.ajouterIngredient(ingredient);
    }

    public List<Ingredient> listerIngredients() {
        return ingredientService.listerIngredients();
    }

    public Ingredient rechercherIngredientParId(int id) {
        return ingredientService.rechercherIngredientParId(id);
    }

    public void modifierStockIngredient(int idIngredient, double nouvelleQuantite) {
        ingredientService.modifierStockIngredient(idIngredient, nouvelleQuantite);
    }

    public Vente enregistrerVente(Employe employe, Vente vente) {
        return venteService.enregistrerVente(employe, vente);
    }

    public List<Vente> listerVentes() {
        return venteService.listerVentes();
    }

    public Production enregistrerProduction(Employe employe, Produit produit, int quantiteProduite) {
        return productionService.enregistrerProduction(employe, produit, quantiteProduite);
    }

    public List<Production> listerProductions() {
        return productionService.listerProductions();
    }
}
