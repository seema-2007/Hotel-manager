public class Booking {

    Customer customer;
    Room room;
    int days;

    Booking(Customer customer, Room room, int days) {
        this.customer = customer;
        this.room = room;
        this.days = days;
    }

    double getBill() {
        return room.price * days;
    }
}