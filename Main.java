import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {

        rooms.add(new Room(101,"Single",1000));
        rooms.add(new Room(102,"Double",1800));
        rooms.add(new Room(103,"Deluxe",2500));

        while(true){

            System.out.println("\n==== HOTEL MANAGEMENT ====");
            System.out.println("1.View Rooms");
            System.out.println("2.Book Room");
            System.out.println("3.Checkout");
            System.out.println("4.View Bookings");
            System.out.println("5.Exit");

            System.out.print("Choice: ");
            int ch=sc.nextInt();

            switch(ch){

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    checkout();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    static void viewRooms(){

        for(Room r:rooms){

            System.out.println(
            "Room "+r.roomNo+
            " | "+r.type+
            " | ₹"+r.price+
            " | "+(r.booked?"Booked":"Available"));
        }
    }

    static void bookRoom(){

        System.out.print("Enter Room Number: ");
        int roomNo=sc.nextInt();
        sc.nextLine();

        for(Room r:rooms){

            if(r.roomNo==roomNo && !r.booked){

                System.out.print("Customer Name: ");
                String name=sc.nextLine();

                System.out.print("Phone: ");
                String phone=sc.nextLine();

                System.out.print("Days: ");
                int days=sc.nextInt();

                Customer c=new Customer(name,phone);
                Booking b=new Booking(c,r,days);

                bookings.add(b);
                r.booked=true;

                System.out.println("Booking Successful.");
                return;
            }
        }

        System.out.println("Room Not Available.");
    }

    static void checkout(){

        System.out.print("Room Number: ");
        int roomNo=sc.nextInt();

        Iterator<Booking> itr=bookings.iterator();

        while(itr.hasNext()){

            Booking b=itr.next();

            if(b.room.roomNo==roomNo){

                System.out.println("Customer : "+b.customer.name);
                System.out.println("Bill : ₹"+b.getBill());

                b.room.booked=false;
                itr.remove();

                System.out.println("Checkout Successful.");
                return;
            }
        }

        System.out.println("Booking Not Found.");
    }

    static void viewBookings(){

        if(bookings.isEmpty()){
            System.out.println("No Bookings.");
            return;
        }

        for(Booking b:bookings){

            System.out.println(
            b.customer.name+
            " | Room "+b.room.roomNo+
            " | "+b.room.type+
            " | Days: "+b.days+
            " | Bill: ₹"+b.getBill());
        }
    }
}