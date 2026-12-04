public class Voiture extends Vehicule implements Entretien {
    protected int nbPlaces;

    public Voiture() {
        super();
        this.nbPlaces = 0;
    }

    public Voiture(String matricule, String marque, int anneeMiseEnCirculation,
            double prixLocationParJour, int nbPlaces) {
        super(matricule, marque, anneeMiseEnCirculation, prixLocationParJour);
        this.nbPlaces = nbPlaces;
    }

    public int getNbPlaces() {
        return nbPlaces;
    }

    public void setNbPlaces(int nbPlaces) {
        this.nbPlaces = nbPlaces;
    }

    @Override
    public double calculerPrixLocation(int nbJours) {
        double prix = prixLocationParJour * nbJours;
        if (nbJours >= 7) {
            prix *= 0.9;
        }
        return prix;
    }

    @Override
    public boolean necessiteRevision(int anneeCourante) {
        return anneeCourante - anneeMiseEnCirculation >= 5;
    }

    @Override
    public String toString() {
        return "Voiture{" + super.toString() + ", nbPlaces=" + nbPlaces + "}";
    }
}
