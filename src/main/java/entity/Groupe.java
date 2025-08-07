package entity;

import java.util.ArrayList;
import java.util.List;

public class Groupe {
    private String nom;
    private Administrateur administrateur;
    private List<Utilisateur> membres;

    public Groupe(String nom, Administrateur administrateur) {
        this.nom = nom;
        this.administrateur = administrateur;
        this.membres = new ArrayList<>();
        membres.add(administrateur);
    }
    public void ajouterMembre(Utilisateur utilisateur) {
        membres.add(utilisateur);
    }
    public void supprimerMembre(Utilisateur utilisateur) {
        membres.remove(utilisateur);
    }
}
