public class Immeuble extends Batiment {
    private int apartmentCount;

    public Immeuble() {
        super();
        this.apartmentCount = 0;
    }

    public Immeuble(String address, int apartmentCount) {
        super(address);
        this.apartmentCount = apartmentCount;
    }

    public int getApartmentCount() {
        return apartmentCount;
    }

    public void setApartmentCount(int apartmentCount) {
        this.apartmentCount = apartmentCount;
    }

    @Override
    public String toString() {
        return "ApartmentBuilding{address='" + getAddress() + "', apartmentCount=" + apartmentCount + "}";
    }
}
