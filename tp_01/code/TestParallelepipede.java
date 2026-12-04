public class TestParallelepipede {
    public static void main(String[] args) {
        Point p = new Point(2, 3);
        Rectangle r = new Rectangle(1, 2, 4, 5);
        Parallelepipede para = new Parallelepipede(3, 4, 6, 7, 8);

        System.out.println(p);
        System.out.println(r);
        System.out.println("Aire du rectangle: " + r.aire());
        System.out.println(para);
        System.out.println("Aire du parallelepipede: " + para.aire());
        System.out.println("Volume du parallelepipede: " + para.volume());
    }
}
