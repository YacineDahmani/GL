public class Disque extends Figure {
    private Point centre;
    private double rayon;

    public Disque() {
        super("Disk");
        this.centre = new Point();
        this.rayon = 0;
    }

    public Disque(Point centre, double rayon) {
        super("Disk");
        this.centre = centre;
        this.rayon = rayon;
    }

    public Point getCentre() {
        return centre;
    }

    public void setCentre(Point centre) {
        this.centre = centre;
    }

    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }

    @Override
    public double aire() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public String toString() {
        return "Disk{name='" + getNom() + "', center=" + centre + ", radius=" + rayon + "}";
    }
}
