public class CompteBancaire {

    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    private static int nbComptes = 0;
    private static double tauxInteretAnnuel = 0.03;
    private static int compteurNumeros = 1000;

    public CompteBancaire() {
        this.numero = compteurNumeros++;
        this.titulaire = "Inconnu";
        this.solde = 0.0;
        this.decouvertAutorise = 0.0;
        nbComptes++;
    }

    public CompteBancaire(String titulaire, double soldeInitial, double decouvertAutorise) {
        this.numero = compteurNumeros++;
        setTitulaire(titulaire);
        this.solde = soldeInitial;
        setDecouvertAutorise(decouvertAutorise);
        nbComptes++;
    }

    public int getNumero() { return numero; }
    
    public String getTitulaire() { return titulaire; }
    public void setTitulaire(String titulaire) {
        if (titulaire != null && !titulaire.trim().isEmpty()) {
            this.titulaire = titulaire;
        } else {
            System.out.println("Erreur : Le titulaire ne peut pas être vide.");
        }
    }

    public double getSolde() { return solde; }
    
    public double getDecouvertAutorise() { return decouvertAutorise; }
    public void setDecouvertAutorise(double decouvertAutorise) {
        if (decouvertAutorise >= 0) {
            this.decouvertAutorise = decouvertAutorise;
        } else {
            System.out.println("Erreur : Le découvert autorisé ne peut pas être négatif.");
        }
    }

    public void afficher() {
        System.out.printf("Compte N°%d | Titulaire: %-10s | Solde: %8.2f MAD | Découvert: %.2f MAD%n", 
                numero, titulaire, solde, decouvertAutorise);
    }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            System.out.println("Montant de dépôt invalide.");
        }
    }

    public void retirer(double montant) {
        if (montant > 0 && montant <= (solde + decouvertAutorise)) {
            solde -= montant;
        } else {
            System.out.println("Retrait refusé.");
        }
    }

    public void virementVers(CompteBancaire autre, double montant) {
        if (montant > 0 && montant <= (solde + decouvertAutorise)) {
            this.solde -= montant;
            autre.solde += montant;
        } else {
            System.out.println("Virement impossible: montant ou solde insuffisant.");
        }
    }

    public double calculerSoldeAvecInterets() {
        solde = solde * (1 + tauxInteretAnnuel);
        return solde;
    }

    public double calculerSoldeAvecInterets(double bonus) {
        double tauxApplique = tauxInteretAnnuel + bonus;
        solde = solde * (1 + tauxApplique);
        return solde;
    }

    public static int getNbComptes() { return nbComptes; }
    public static double getTauxInteretAnnuel() { return tauxInteretAnnuel; }
    public static void setTauxInteretAnnuel(double taux) { tauxInteretAnnuel = taux; }
}