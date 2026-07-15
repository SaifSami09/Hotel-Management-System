import java.util.*;

class Hotel {
    public List<Room> rooms = new ArrayList<>();
    public Map<String, Booking> bookings = new HashMap<>();

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void showAvailableRooms() {
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(room.getRoomNumber() + " - " + room.getRoomType());
            }
        }
    }

    public String bookRoom(String name, String phone, int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && room.isAvailable()) {
                room.bookRoom();
                Guest guest = new Guest(name, phone);
                Booking booking = new Booking(guest, room);
                bookings.put(booking.getBookingId(), booking);
                return booking.getBookingId();
            }
        }
        return null;
    }

    public void checkout(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking != null) {
            booking.getRoom().checkoutRoom();
            bookings.remove(bookingId);
            System.out.println("Checkout successful!");
        } else {
            System.out.println("Invalid Booking ID");
        }
    }

    public void viewBookings() {
        for (Booking booking : bookings.values()) {
            System.out.println("Booking ID: " + booking.getBookingId());
            System.out.println("Guest: " + booking.getGuest().getName());
            System.out.println("Room: " + booking.getRoom().getRoomNumber());
        }
    }
}
