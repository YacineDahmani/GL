public class TestBatiment {
    public static void main(String[] args) {
        Batiment building = new Batiment("1 Main Street");
        Maison house = new Maison("2 Oak Street", 5);
        Immeuble apartmentBuilding = new Immeuble("3 Park Avenue", 12);

        System.out.println(building);
        System.out.println(house);
        System.out.println(apartmentBuilding);

        house.setRoomCount(6);
        apartmentBuilding.setApartmentCount(14);

        System.out.println("Updated house: " + house);
        System.out.println("Updated apartment building: " + apartmentBuilding);
    }
}
