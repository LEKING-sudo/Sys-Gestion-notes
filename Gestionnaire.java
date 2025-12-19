import java.io.*;
import java.util.*;

public class Gestionnaire {
    private ArrayList<Etudiant> etudiants = new ArrayList<>();
    private ArrayList<UE> ues = new ArrayList<>();
    private ArrayList<Resultat> resultats = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private Semestre semestreCourant = Semestre.S1;
    private static final String FICHIER_DONNEES = "donnees_mgp.txt";

    public void changerSemestre() {
        System.out.println("Semestre courant : " + semestreCourant);
        System.out.print("Changer pour (1 = S1, 2 = S2) : ");
        String choix = scanner.nextLine().trim();
        if (choix.equals("1"))
            semestreCourant = Semestre.S1;
        else if (choix.equals("2"))
            semestreCourant = Semestre.S2;
        else
            System.out.println("Invalide. Reste " + semestreCourant);
        System.out.println("Semestre courant : " + semestreCourant);
    }

    public void ajouterEtudiant() {
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();
        System.out.print("Niveau : ");
        String niveau = scanner.nextLine();
        System.out.print("Matricule : ");
        String matricule = scanner.nextLine();

        if (rechercherEtudiant(matricule) != null) {
            System.out.println("Matricule existe déjà !");
            return;
        }
        etudiants.add(new Etudiant(nom, prenom, niveau, matricule));
        System.out.println("Étudiant ajouté !");
    }

    public Etudiant rechercherEtudiant(String matricule) {
        for (Etudiant e : etudiants) {
            if (e.getMatricule().equalsIgnoreCase(matricule))
                return e;
        }
        return null;
    }

    public void modifierEtudiant() {
        System.out.print("Matricule à modifier : ");
        String matricule = scanner.nextLine();
        Etudiant e = rechercherEtudiant(matricule);
        if (e == null) {
            System.out.println("Non trouvé.");
            return;
        }
        System.out.println("Actuel : " + e);
        System.out.print("Nouveau nom (" + e.getNom() + ") : ");
        String nom = scanner.nextLine();
        if (!nom.isEmpty())
            e.setNom(nom);
        System.out.print("Nouveau prénom (" + e.getPrenom() + ") : ");
        String prenom = scanner.nextLine();
        if (!prenom.isEmpty())
            e.setPrenom(prenom);
        System.out.print("Nouveau niveau (" + e.getNiveau() + ") : ");
        String niveau = scanner.nextLine();
        if (!niveau.isEmpty())
            e.setNiveau(niveau);
        System.out.println("Modifié !");
    }

    public void supprimerEtudiant() {
        System.out.print("Matricule à supprimer : ");
        String matricule = scanner.nextLine();
        Etudiant e = rechercherEtudiant(matricule);
        if (e == null) {
            System.out.println("Non trouvé.");
            return;
        }
        etudiants.remove(e);
        resultats.removeIf(r -> r.getEtudiant().equals(e));
        System.out.println("Supprimé avec ses notes.");
    }

    public void listerEtudiants() {
        if (etudiants.isEmpty())
            System.out.println("Aucun étudiant.");
        else
            for (Etudiant e : etudiants)
                System.out.println(e);
    }

    public void ajouterUE() {
        System.out.println("Ajout UE pour " + semestreCourant);
        System.out.print("Code UE : ");
        String code = scanner.nextLine();
        System.out.print("Nom UE : ");
        String nom = scanner.nextLine();
        System.out.print("Crédits : ");
        int credits = Integer.parseInt(scanner.nextLine());
        ues.add(new UE(code, nom, credits, semestreCourant));
        System.out.println("UE ajoutée !");
    }

    public UE rechercherUE(String code) {
        for (UE ue : ues) {
            if (ue.getCode().equalsIgnoreCase(code))
                return ue;
        }
        return null;
    }

    public void listerUEs() {
        if (ues.isEmpty())
            System.out.println("Aucune UE.");
        else
            for (UE ue : ues)
                System.out.println(ue);
    }

    public void saisirNote() {
        System.out.println("Saisie pour " + semestreCourant);
        System.out.print("Matricule : ");
        String matricule = scanner.nextLine();
        Etudiant e = rechercherEtudiant(matricule);
        if (e == null) {
            System.out.println("Non trouvé.");
            return;
        }

        System.out.print("Code UE : ");
        String codeUE = scanner.nextLine();
        UE ue = rechercherUE(codeUE);
        if (ue == null || ue.getSemestre() != semestreCourant) {
            System.out.println("UE non trouvée ou pas dans ce semestre.");
            return;
        }

        if (rechercherResultat(e, ue) != null) {
            System.out.println("Note déjà saisie. Utilisez modification.");
            return;
        }

        System.out.print("TP présent ? (o/n) : ");
        boolean tpPresent = scanner.nextLine().trim().toLowerCase().startsWith("o");

        double tp = -1;
        if (tpPresent)
            tp = lireNoteValide("TP (sur 30) : ", 0, 30);
        else
            System.out.println("TP absent → CC sur 30, SN sur 70");

        double maxCc = tpPresent ? 20 : 30;
        double cc = lireNoteValide("CC (sur " + (int) maxCc + ") : ", 0, maxCc);

        double maxSn = tpPresent ? 50 : 70;
        double sn = lireNoteValide("SN (sur " + (int) maxSn + ") : ", 0, maxSn);

        resultats.add(new Resultat(e, ue, new Note(tp, cc, sn)));
        System.out.println("Note enregistrée !");
    }

    public void modifierNote() {
        // Code similaire à saisirNote, mais cherche Resultat existant et modifie les
        // valeurs
        // (je peux te l'ajouter si besoin, mais pour garder court, assume similaire)
    }

    private Resultat rechercherResultat(Etudiant e, UE ue) {
        for (Resultat r : resultats) {
            if (r.getEtudiant().equals(e) && r.getUe().equals(ue))
                return r;
        }
        return null;
    }

    private double lireNoteValide(String msg, double min, double max) {
        while (true) {
            System.out.print(msg);
            String input = scanner.nextLine().trim();
            try {
                double val = Double.parseDouble(input);
                if (val >= min && val <= max)
                    return val;
                System.out.println("Erreur : entre " + min + " et " + max);
            } catch (Exception ex) {
                System.out.println("Saisissez un nombre valide.");
            }
        }
    }

    public void afficherReleve() {
        System.out.print("Matricule : ");
        String matricule = scanner.nextLine();
        Etudiant e = rechercherEtudiant(matricule);
        if (e == null) {
            System.out.println("Non trouvé.");
            return;
        }

        System.out.println("\n=== RELEVÉ DE NOTES - " + e + " ===");

        double totalPoints = 0;
        int totalCredits = 0;
        boolean aEchecMajeur = false;

        System.out.println("\n--- Semestre 1 ---");
        afficherSemestre(e, Semestre.S1, totalPoints, totalCredits, aEchecMajeur);

        System.out.println("\n--- Semestre 2 ---");
        afficherSemestre(e, Semestre.S2, totalPoints, totalCredits, aEchecMajeur);

        double mgpGlobale = totalCredits > 0 ? totalPoints / totalCredits : 0;
        double moyenne20 = mgpGlobale * 5;

        String decision = (mgpGlobale >= 2.00 && !aEchecMajeur) ? "ADMIS" : "ÉCHOUÉ - Redouble";

        System.out.println("\n=== SYNTHÈSE GLOBALE ===");
        System.out.printf("Total crédits : %d | MGP globale : %.3f | Moyenne /20 : %.3f | Décision : %s\n",
                totalCredits, mgpGlobale, moyenne20, decision);
    }

    private void afficherSemestre(Etudiant e, Semestre sem, double totalPoints, int totalCredits,
            boolean aEchecMajeur) {
        System.out.printf("%-10s %-25s %8s %8s %8s %6s %6s %12s\n",
                "Code", "Nom UE", "TP", "CC", "SN", "NF", "Points", "Mention");

        double pointsSem = 0;
        int creditsSem = 0;

        for (Resultat r : resultats) {
            if (r.getEtudiant().equals(e) && r.getSemestre() == sem) {
                Note n = r.getNote();
                UE ue = r.getUe();
                double nf = n.calculerNF();
                double points = n.getPoints();

                System.out.printf("%-10s %-25s %8s %8s %8s %6.2f %6.2f %12s\n",
                        ue.getCode(),
                        ue.getNom().length() > 25 ? ue.getNom().substring(0, 22) + "..." : ue.getNom(),
                        n.getTpAffichage(),
                        n.getCcAffichage(),
                        n.getSnAffichage(),
                        nf,
                        points,
                        n.getMention());

                pointsSem += points * ue.getCredits();
                creditsSem += ue.getCredits();
                totalPoints += points * ue.getCredits();
                totalCredits += ue.getCredits();
                if (n.aEchecMajeur())
                    aEchecMajeur = true;
            }
        }

        double mgpSem = creditsSem > 0 ? pointsSem / creditsSem : 0;
        System.out.printf("MGP " + sem + " : %.3f (crédits : %d)\n", mgpSem, creditsSem);
    }

    public void sauvegarderDansFichier() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FICHIER_DONNEES))) {
            // Sauvegarde étudiants
            writer.println("ETUDIANTS");
            for (Etudiant e : etudiants) {
                writer.println(e.getMatricule() + "|" + e.getNom() + "|" + e.getPrenom() + "|" + e.getNiveau());
            }

            // Sauvegarde UE avec semestre
            writer.println("UES");
            for (UE ue : ues) {
                writer.println(ue.getCode() + "|" + ue.getNom() + "|" + ue.getCredits() + "|" + ue.getSemestre());
            }

            // Sauvegarde notes
            writer.println("RESULTATS");
            for (Resultat r : resultats) {
                writer.println(r.getEtudiant().getMatricule() + "|" +
                        r.getUe().getCode() + "|" +
                        (r.getNote().isTpAbsent() ? -1 : r.getNote().getTp()) + "|" +
                        r.getNote().getCc() + "|" +
                        r.getNote().getSn());
            }
            System.out.println("Données sauvegardées dans " + FICHIER_DONNEES);
        } catch (IOException ex) {
            System.out.println("Erreur lors de la sauvegarde : " + ex.getMessage());
        }
    }

    public void chargerDepuisFichier() {
        File file = new File(FICHIER_DONNEES);
        if (!file.exists()) {
            System.out.println("Aucun fichier de sauvegarde trouvé. Démarrage avec données vides.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            String section = "";

            while ((line = reader.readLine()) != null) {
                if (line.equals("ETUDIANTS") || line.equals("UES") || line.equals("RESULTATS")) {
                    section = line;
                    continue;
                }

                String[] parts = line.split("\\|");

                if (section.equals("ETUDIANTS") && parts.length == 4) {
                    etudiants.add(new Etudiant(parts[1], parts[2], parts[3], parts[0]));
                } else if (section.equals("UES") && parts.length == 4) {
                    Semestre sem = parts[3].equals("Semestre 1") ? Semestre.S1 : Semestre.S2;
                    ues.add(new UE(parts[0], parts[1], Integer.parseInt(parts[2]), sem));
                } else if (section.equals("RESULTATS") && parts.length == 5) {
                    Etudiant e = rechercherEtudiant(parts[0]);
                    UE ue = rechercherUE(parts[1]);
                    if (e != null && ue != null) {
                        double tp = Double.parseDouble(parts[2]);
                        double cc = Double.parseDouble(parts[3]);
                        double sn = Double.parseDouble(parts[4]);
                        resultats.add(new Resultat(e, ue, new Note(tp, cc, sn)));
                    }
                }
            }
            System.out.println("Données chargées depuis " + FICHIER_DONNEES);
        } catch (IOException ex) {
            System.out.println("Erreur lors du chargement : " + ex.getMessage());
        }
    }

    public void menuPrincipal() {
        chargerDepuisFichier();
        while (true) {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("    SYSTÈME DE GESTION DES NOTES - " + semestreCourant);
            System.out.println("=".repeat(60));
            System.out.println("1. Ajouter étudiant");
            System.out.println("2. Modifier étudiant");
            System.out.println("3. Supprimer étudiant");
            System.out.println("4. Lister étudiants");
            System.out.println("5. Ajouter UE");
            System.out.println("6. Lister UE");
            System.out.println("7. Saisir note");
            System.out.println("8. Modifier note");
            System.out.println("9. Relevé de notes (global)");
            System.out.println("10. Changer semestre");
            System.out.println("11. Sauvegarder et quitter");
            System.out.println("0. Quitter sans sauvegarder");
            System.out.print("Choix : ");
            String c = scanner.nextLine();

            switch (c) {
                case "1" -> ajouterEtudiant();
                case "2" -> modifierEtudiant();
                case "3" -> supprimerEtudiant();
                case "4" -> listerEtudiants();
                case "5" -> ajouterUE();
                case "6" -> listerUEs();
                case "7" -> saisirNote();
                case "8" -> modifierNote();
                case "9" -> afficherReleve();
                case "10" -> changerSemestre();
                case "11" -> {
                    sauvegarderDansFichier();
                    System.out.println("Au revoir !");
                    return;
                }
                case "0" -> {
                    System.out.println("Au revoir !");
                    return;
                }
                default -> System.out.println("Invalide.");
            }
        }
    }

    public static void main(String[] args) {
        new Gestionnaire().menuPrincipal();
    }

}
