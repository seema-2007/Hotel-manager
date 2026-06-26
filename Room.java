public class Room {
    int roomNo;
    String type;
    double price;
    boolean booked;

    Room(int roomNo, String type, double price) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.booked = false;
    }
}