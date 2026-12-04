public class Rectangle extends Point {
    private int longueur;
    private int largeur;

    public Rectangle() {
        super();
        this.longueur = 0;
        this.largeur = 0;
    }

    public Rectangle(int x, int y, int longueur, int largeur) {
        super(x, y);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public int getLongueur() {
        return longueur;
    }

    public void setLongueur(int longueur) {
        this.longueur = longueur;
    }

    public int getLargeur() {
        return largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    public int aire() {
        return longueur * largeur;
    }

    @Override
    public String toString() {
        return "Rectangle{x=" + getX() + ", y=" + getY() + ", longueur=" + longueur + ", largeur=" + largeur + "}";
    }
}
