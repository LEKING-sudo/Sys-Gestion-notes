public class UE {
    private String code;
    private String nom;
    private int credits;
    private Semestre semestre;

    public UE(String code, String nom, int credits, Semestre semestre) {
        this.code = code;
        this.nom = nom;
        this.credits = credits;
        this.semestre = semestre;
    }

    public String getCode() { return code; }
    public String getNom() { return nom; }
    public int getCredits() { return credits; }
    public Semestre getSemestre() { return semestre; }

    public void setNom(String nom) { this.nom = nom; }
    public void setCredits(int credits) { this.credits = credits; }

    @Override
    public String toString() {
        return code + " - " + nom + " (" + credits + " crédits, " + semestre + ")";
    }

}
