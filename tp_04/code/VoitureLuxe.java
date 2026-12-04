public class VoitureLuxe extends Voiture {
    private boolean assurancePremium;

    public VoitureLuxe() {
        super();
        this.assurancePremium = false;
    }

    public VoitureLuxe(String matricule, String marque, int anneeMiseEnCirculation,
            double prixLocationParJour, int nbPlaces, boolean assurancePremium) {
        super(matricule, marque, anneeMiseEnCirculation, prixLocationParJour, nbPlaces);
        this.assurancePremium = assurancePremium;
    }

    public boolean isAssurancePremium() {
        return assurancePremium;
    }

    public void setAssurancePremium(boolean assurancePremium) {
        this.assurancePremium = assurancePremium;
    }

    @Override
    public double calculerPrixLocation(int nbJours) {
        double prix = super.calculerPrixLocation(nbJours) * 1.2;
        if (assurancePremium) {
            prix += 2000 * nbJours;
        }
        return prix;
    }

    @Override
    public String toString() {
        return "VoitureLuxe{" + super.toString() + ", assurancePremium=" + assurancePremium + "}";
    }
}
