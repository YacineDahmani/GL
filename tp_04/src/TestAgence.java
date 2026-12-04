public class TestAgence {
    public static void main(String[] args) {
        Agence agence = new Agence();
        Voiture voiture1 = new Voiture("AA-100-AA", "Renault", 2021, 5000, 5);
        Voiture voiture2 = new Voiture("BB-200-BB", "Peugeot", 2024, 6000, 5);
        Camion camion1 = new Camion("CC-300-CC", "Volvo", 2022, 12000, 10);
        Camion camion2 = new Camion("DD-400-DD", "Mercedes", 2019, 15000, 15);
        VoitureLuxe voitureLuxe = new VoitureLuxe("EE-500-EE", "BMW", 2023, 20000, 4, true);

        agence.ajouterVehicule(voiture1);
        agence.ajouterVehicule(voiture2);
        agence.ajouterVehicule(camion1);
        agence.ajouterVehicule(camion2);
        agence.ajouterVehicule(voitureLuxe);
        System.out.println("Ajout d'un doublon : "
                + agence.ajouterVehicule(new Voiture("AA-100-AA", "Autre marque", 2025, 4000, 5)));

        System.out.println("\nParc de l'agence :");
        agence.afficherParc();

        System.out.println("\nVehicule le plus cher pour 10 jours :");
        System.out.println(agence.plusCher(10));

        System.out.println("\nVehicules a reviser en 2026 :");
        agence.afficherAReviser(2026);

        System.out.println("\nChiffre d'affaires estime pour 10 jours : "
                + agence.chiffreAffairesEstime(10) + " DA");
        System.out.println("Nombre total de vehicules crees : " + Vehicule.getNbVehicules());

        System.out.println("\nQuestions de reflexion :");
        System.out.println("a) Vehicule est abstraite car son calcul de prix depend du type. "
                + "On ne peut pas instancier une classe abstraite.");
        System.out.println("b) plusCher appelle calculerPrixLocation de chaque vehicule; "
                + "le polymorphisme choisit la redefinition de sa classe concrete.");
        System.out.println("c) La surcharge utilise le meme nom avec des parametres differents "
                + "(constructeurs); la redefinition remplace une methode heritee "
                + "(calculerPrixLocation).");
    }
}
