public class TestBanque {
    public static void main(String[] args) {
        // 1. Créer une banque 'MarocBank' (capacité 1500)
        Banque marocBank = new Banque("MarocBank", 1500);

        // 2. Créer trois comptes c1, c2 et c3
        CompteBancaire c1 = new CompteBancaire("Ali", 1000.0, 500.0);
        CompteBancaire c2 = new CompteBancaire("Sara", 2000.0, 300.0);
        CompteBancaire c3 = new CompteBancaire("Karim", 1500.0, 200.0);

        // 3. Les ajouter à la banque
        marocBank.ajouterCompte(c1);
        marocBank.ajouterCompte(c2);
        marocBank.ajouterCompte(c3);

        // 4. Effectuer : dépôt/retrait sur c1 et virement de c2 vers c3
        c1.deposer(500);
        c1.retirer(1200); // Autorisé car 1500 + 500 > 1200
        c2.virementVers(c3, 400);

        // 5. Afficher tous les comptes
        marocBank.afficherTous();

        // 6. Appeler sur c2 les méthodes de calcul d'intérêts
        System.out.println("\n--- Application des intérêts sur c2 ---");
        System.out.println("Solde c2 avant intérêts: " + c2.getSolde() + " MAD");
        
        c2.calculerSoldeAvecInterets();
        System.out.println("Solde c2 après intérêts (taux standard): " + String.format("%.2f", c2.getSolde()) + " MAD");
        
        c2.calculerSoldeAvecInterets(0.015);
        System.out.println("Solde c2 après intérêts (bonus +0.015): " + String.format("%.2f", c2.getSolde()) + " MAD");

        // 7. Afficher le nombre total de comptes créés et le taux d'intérêt annuel
        System.out.println("\n--- Statistiques Banque ---");
        System.out.println("Nombre total de comptes créés : " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'intérêt annuel commun    : " + CompteBancaire.getTauxInteretAnnuel());
    }
}