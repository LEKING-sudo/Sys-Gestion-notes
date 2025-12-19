public enum Semestre {
    S1("Semestre 1"),
    S2("Semestre 2");

    private final String nom;

    Semestre(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return nom;
    }

}
