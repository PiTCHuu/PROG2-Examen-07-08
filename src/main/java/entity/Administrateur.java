package entity;

public class Administrateur extends Moderateur {
    public Administrateur(String identifiant, String nomUtilisateur, String email) {
        super(identifiant, nomUtilisateur, email);
    }

    public void supprimerUtilisateur(Groupe groupe, Utilisateur utilisateur) {
        if (!utilisateur.equals(this)) {
            groupe.supprimerMembre(utilisateur);
        }
    }
}
