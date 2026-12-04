public class Maison extends Batiment {
    private int roomCount;

    public Maison() {
        super();
        this.roomCount = 0;
    }

    public Maison(String address, int roomCount) {
        super(address);
        this.roomCount = roomCount;
    }

    public int getRoomCount() {
        return roomCount;
    }

    public void setRoomCount(int roomCount) {
        this.roomCount = roomCount;
    }

    @Override
    public String toString() {
        return "House{address='" + getAddress() + "', roomCount=" + roomCount + "}";
    }
}
