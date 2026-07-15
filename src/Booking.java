import java.util.*;

class Booking {
    private String bookingId;
    private Guest guest;
    private Room room;

    public Booking(Guest guest, Room room) {
        this.bookingId = UUID.randomUUID().toString();
        this.guest = guest;
        this.room = room;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }
}
