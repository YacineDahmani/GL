public class Batiment {
    private String address;

    public Batiment() {
        this.address = "";
    }

    public Batiment(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Building{address='" + address + "'}";
    }
}
