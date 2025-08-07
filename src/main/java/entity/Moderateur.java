package entity;

public class Moderateur extends UtilisateurStandard {
    public Moderateur(String identifiant, String nomUtilisateur, String email) {
        super(identifiant, nomUtilisateur, email);
    }

    public void supprimerPublication(Utilisateur utilisateur, int index) {
        if (index >= 0 && index < utilisateur.publications.size()) {
            utilisateur.publications.remove(index);
        }
    }

    public void supprimerCommentaire(Utilisateur utilisateur, int index) {
        if (index >= 0 && index < utilisateur.commentaires.size()) {
            utilisateur.commentaires.remove(index);
        }
    }
}
