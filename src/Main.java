import java.util.*;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        // Add Rooms
        hotel.addRoom(new StandardRoom(101));
        hotel.addRoom(new DeluxeRoom(102));
        hotel.addRoom(new StandardRoom(103));
        hotel.addRoom(new StandardRoom(104));
        hotel.addRoom(new StandardRoom(105));
        hotel.addRoom(new DeluxeRoom(109));
        while (true) {
            System.out.println("\n1. Show Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Checkout");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    hotel.showAvailableRooms();
                    break;

                case 2:
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();

                    String bookingId = hotel.bookRoom(name, phone, roomNo);
                    if (bookingId != null)
                        System.out.println("Booking Successful! ID: " + bookingId);
                    else
                        System.out.println("Room not available!");
                    break;

                case 3:
                    System.out.print("Enter Booking ID: ");
                    sc.nextLine();
                    String id = sc.nextLine();
                    hotel.checkout(id);
                    break;

                case 4:
                    hotel.viewBookings();
                    break;

                case 5:
                    System.exit(0);
            }
        }

    }
}