public class Camion extends Vehicule implements Entretien {
    private double capaciteCharge;

    public Camion() {
        super();
        this.capaciteCharge = 0;
    }

    public Camion(String matricule, String marque, int anneeMiseEnCirculation,
            double prixLocationParJour, double capaciteCharge) {
        super(matricule, marque, anneeMiseEnCirculation, prixLocationParJour);
        this.capaciteCharge = capaciteCharge;
    }

    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    public void setCapaciteCharge(double capaciteCharge) {
        this.capaciteCharge = capaciteCharge;
    }

    @Override
    public double calculerPrixLocation(int nbJours) {
        return prixLocationParJour * nbJours + 500 * capaciteCharge;
    }

    @Override
    public boolean necessiteRevision(int anneeCourante) {
        return anneeCourante - anneeMiseEnCirculation > 3;
    }

    @Override
    public String toString() {
        return "Camion{" + super.toString() + ", capaciteCharge=" + capaciteCharge + " tonnes}";
    }
}
