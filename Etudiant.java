public class Etudiant {
    private String nom;
    private String prenom;
    private String niveau;
    private String matricule;

    public Etudiant(String nom, String prenom, String niveau, String matricule) {
        this.nom = nom;
        this.prenom = prenom;
        this.niveau = niveau;
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNiveau() {
        return niveau;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    @Override
    public String toString() {
        return matricule + " - " + nom.toUpperCase() + " " + prenom + " (" + niveau + ")";
    }

}
