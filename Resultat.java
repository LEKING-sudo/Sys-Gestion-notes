public class Resultat {
    private Etudiant etudiant;
    private UE ue;
    private Note note;

    public Resultat(Etudiant etudiant, UE ue, Note note) {
        this.etudiant = etudiant;
        this.ue = ue;
        this.note = note;
    }

    public Etudiant getEtudiant() { return etudiant; }
    public UE getUe() { return ue; }
    public Note getNote() { return note; }
    public Semestre getSemestre() { return ue.getSemestre(); }

    public double getContributionMGP() {
        return note.getPoints() * ue.getCredits();
    }

    @Override
    public String toString() {
        return ue.getCode() + " | TP: " + note.getTpAffichage() +
               " | CC: " + note.getCcAffichage() +
               " | SN: " + note.getSnAffichage() +
               " | NF: " + String.format("%.2f", note.calculerNF()) +
               " | Points: " + String.format("%.2f", note.getPoints()) +
               " | " + note.getMention();
    }

}
