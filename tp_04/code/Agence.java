import java.util.ArrayList;

public class Agence {
    private ArrayList<Vehicule> parc;

    public Agence() {
        this.parc = new ArrayList<>();
    }

    public ArrayList<Vehicule> getParc() {
        return parc;
    }

    public void setParc(ArrayList<Vehicule> parc) {
        this.parc = parc;
    }

    public boolean ajouterVehicule(Vehicule vehicule) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Un vehicule ne peut pas etre null.");
        }
        if (parc.contains(vehicule)) {
            return false;
        }
        parc.add(vehicule);
        return true;
    }

    public void afficherParc() {
        for (Vehicule vehicule : parc) {
            System.out.println(vehicule);
        }
    }

    public Vehicule plusCher(int nbJours) {
        if (parc.isEmpty()) {
            throw new IllegalStateException("Le parc ne contient aucun vehicule.");
        }
        Vehicule plusCher = parc.get(0);
        for (Vehicule vehicule : parc) {
            if (vehicule.calculerPrixLocation(nbJours) > plusCher.calculerPrixLocation(nbJours)) {
                plusCher = vehicule;
            }
        }
        return plusCher;
    }

    public void afficherAReviser(int annee) {
        for (Vehicule vehicule : parc) {
            if (vehicule instanceof Entretien && ((Entretien) vehicule).necessiteRevision(annee)) {
                System.out.println(vehicule);
            }
        }
    }

    public double chiffreAffairesEstime(int nbJours) {
        double chiffreAffaires = 0;
        for (Vehicule vehicule : parc) {
            chiffreAffaires += vehicule.calculerPrixLocation(nbJours);
        }
        return chiffreAffaires;
    }
}
