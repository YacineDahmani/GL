public abstract class Figure {
    private String nom;

    public Figure() {
        this.nom = "";
    }

    public Figure(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public abstract double aire();

    @Override
    public abstract String toString();
}
