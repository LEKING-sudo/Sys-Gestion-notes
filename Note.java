public class Note {
    private double tp;
    private double cc;
    private double sn;
    private boolean tpAbsent;

    public Note(double tp, double cc, double sn) {
        if (tp == -1) {
            this.tpAbsent = true;
            this.tp = 0;
        } else {
            this.tpAbsent = false;
            this.tp = tp;
        }
        this.cc = cc;
        this.sn = sn;
    }

    public double calculerNF() {
        if (tpAbsent) {
            return (cc / 30.0 * 30) + (sn / 70.0 * 70);
        } else {
            return (tp / 30.0 * 30) + (cc / 20.0 * 20) + (sn / 50.0 * 50);
        }
    }

    public double getPoints() {
        double nf = calculerNF();
        if (nf < 35)
            return 0.00;
        if (nf < 40)
            return 1.00;
        if (nf < 45)
            return 1.30;
        if (nf < 50)
            return 1.70;
        if (nf < 55)
            return 2.00;
        if (nf < 60)
            return 2.30;
        if (nf < 65)
            return 2.70;
        if (nf < 70)
            return 3.00;
        if (nf < 75)
            return 3.30;
        if (nf < 80)
            return 3.70;
        return 4.00;
    }

    public String getMention() {
        double nf = calculerNF();
        if (nf < 35)
            return "Échec";
        if (nf < 50)
            return "CANT";
        if (nf < 60)
            return "Passable";
        if (nf < 70)
            return "Assez Bien";
        if (nf < 80)
            return "Bien";
        return "Très Bien";
    }

    public boolean estValide() {
        return calculerNF() >= 50;
    }

    public boolean aEchecMajeur() {
        return calculerNF() < 35;
    }

    public String getTpAffichage() {
        return tpAbsent ? "Absent" : String.format("%.2f", tp);
    }

    public String getCcAffichage() {
        return String.format("%.2f", cc) + (tpAbsent ? "/30" : "/20");
    }

    public String getSnAffichage() {
        return String.format("%.2f", sn) + (tpAbsent ? "/70" : "/50");
    }

    public double getTp() {
        return tp;
    }

    public double getCc() {
        return cc;
    }

    public double getSn() {
        return sn;
    }

    public boolean isTpAbsent() {
        return tpAbsent;
    }

    public void setTp(double tp) {
        if (tp == -1) {
            this.tpAbsent = true;
            this.tp = 0;
        } else {
            this.tpAbsent = false;
            this.tp = tp;
        }
    }

    public void setCc(double cc) {
        this.cc = cc;
    }

    public void setSn(double sn) {
        this.sn = sn;
    }

}
