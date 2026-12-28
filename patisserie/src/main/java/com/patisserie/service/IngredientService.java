package main.java.com.patisserie.service;

import com.patisserie.model.Ingredient;

import java.util.ArrayList;
import java.util.List;

public class IngredientService {
    private final List<Ingredient> ingredients = new ArrayList<>();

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

    public void modifierStockIngredient(int idIngredient, double nouvelleQuantite) {
        Ingredient ingredient = rechercherIngredientParId(idIngredient);

        if (nouvelleQuantite < 0) {
            throw new IllegalArgumentException(
                    "La quantite en stock ne peut pas etre negative");
        }

        ingredient.setQuantiteStock(nouvelleQuantite);
    }
}
