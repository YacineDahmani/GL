import java.util.Objects;

public abstract class Vehicule {
    protected String matricule;
    protected String marque;
    protected int anneeMiseEnCirculation;
    protected double prixLocationParJour;
    protected static int nbVehicules;

    public Vehicule() {
        this("", "", 0, 0);
    }

    public Vehicule(String matricule, String marque, int anneeMiseEnCirculation, double prixLocationParJour) {
        this.matricule = matricule;
        this.marque = marque;
        this.anneeMiseEnCirculation = anneeMiseEnCirculation;
        this.prixLocationParJour = prixLocationParJour;
        nbVehicules++;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getAnneeMiseEnCirculation() {
        return anneeMiseEnCirculation;
    }

    public void setAnneeMiseEnCirculation(int anneeMiseEnCirculation) {
        this.anneeMiseEnCirculation = anneeMiseEnCirculation;
    }

    public double getPrixLocationParJour() {
        return prixLocationParJour;
    }

    public void setPrixLocationParJour(double prixLocationParJour) {
        this.prixLocationParJour = prixLocationParJour;
    }

    public static int getNbVehicules() {
        return nbVehicules;
    }

    public abstract double calculerPrixLocation(int nbJours);

    @Override
    public String toString() {
        return "Vehicule{matricule='" + matricule + "', marque='" + marque
                + "', anneeMiseEnCirculation=" + anneeMiseEnCirculation
                + ", prixLocationParJour=" + prixLocationParJour + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vehicule)) {
            return false;
        }
        Vehicule other = (Vehicule) obj;
        return Objects.equals(matricule, other.matricule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricule);
    }
}
