package main.java.com.patisserie.service;

import com.patisserie.model.Employe;
import com.patisserie.model.RoleEmploye;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EmployeService {
    private final List<Employe> employes = new ArrayList<>();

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

    public boolean loginEstUnique(String login) {
        if (login == null || login.isBlank()){
            throw new IllegalArgumentException("le login ne peut pas etre vide");
        }
        return employes.stream()
                .noneMatch(employe -> Objects.equals(employe.getLogin(), login));
    }

    public Employe connecterEmploye(String login, String motDePasse) {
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
}
