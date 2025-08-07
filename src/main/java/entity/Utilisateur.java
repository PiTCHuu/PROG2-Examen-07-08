package entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Utilisateur {
    protected String identifiant;
    protected String nomUtilisateur;
    protected String email;
    protected LocalDateTime dateCreation;
    protected List<String> publications;
    protected List<String> commentaires;

    public Utilisateur(String identifiant, String nomUtilisateur, String email) {
        this.identifiant = identifiant;
        this.nomUtilisateur = nomUtilisateur;
        this.email = email;
        this.dateCreation = LocalDateTime.now();
        this.publications = new ArrayList<>();
        this.commentaires = new ArrayList<>();
    }
    public void publier(String contenu) {
        publications.add(contenu);
    }
    public void commenter(String commentaire) {
        commentaires.add(commentaire);
    }
    public String getNomUtilisateur() {
        return nomUtilisateur;
    }
}

