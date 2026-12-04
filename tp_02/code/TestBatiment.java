public class TestBatiment {
    public static void main(String[] args) {
        Batiment building = new Batiment("Block 1");
        Maison house = new Maison("1100 log", 3);
        Immeuble apartmentBuilding = new Immeuble("22 JumpStreet", 12);

        System.out.println(building);
        System.out.println(house);
        System.out.println(apartmentBuilding);

        house.setRoomCount(6);
        apartmentBuilding.setApartmentCount(14);

        System.out.println("updated house: " + house);
        System.out.println("updated building: " + apartmentBuilding);


    }
}
