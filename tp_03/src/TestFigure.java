public class TestFigure {
    public static void main(String[] args) {
        Figure[] figures = {
            new Disque(new Point(2, 3), 5),
            new Rectangle(4, 6)
        };

        for (Figure figure : figures) {
            System.out.println(figure);
            System.out.println("area: " + figure.aire());
        }

        Disque disque = new Disque();
        disque.setCentre(new Point(1, 1));
        disque.setRayon(3);
        disque.setNom(" disk ssd");

        Rectangle rectangle = new Rectangle();
        rectangle.setLongueur(8);
        rectangle.setLargeur(2);
        rectangle.setNom("shaprp rec");

        System.out.println(disque);
        System.out.println("area: " + disque.aire());
        System.out.println(rectangle);
        System.out.println("area: " + rectangle.aire());
    }
}
