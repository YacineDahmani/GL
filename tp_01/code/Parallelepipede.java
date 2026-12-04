public class Parallelepipede extends Rectangle {
    private int hauteur;

    public Parallelepipede() {
        super();
        this.hauteur = 0;
    }

    public Parallelepipede(int x, int y, int longueur, int largeur, int hauteur) {
        super(x, y, longueur, largeur);
        this.hauteur = hauteur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public void setHauteur(int hauteur) {
        this.hauteur = hauteur;
    }

    @Override
    public int aire() {
        return 2 * (getLongueur() * getLargeur() + getLongueur() * hauteur + getLargeur() * hauteur);
    }

    public int volume() {
        return getLongueur() * getLargeur() * hauteur;
    }

    @Override
    public String toString() {
        return "Parallelepipede{x =" + getX() + ", y= " + getY() + ", longueur=" + getLongueur() + ", largeur=" + getLargeur() + ", hauteur=" + hauteur + "}";
    }
}
