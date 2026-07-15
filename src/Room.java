abstract class Room {
    private int roomNumber;
    private double price;
    private boolean isAvailable;

    public Room(int roomNumber, double price) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.isAvailable = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void bookRoom() {
        isAvailable = false;
    }

    public void checkoutRoom() {
        isAvailable = true;
    }

    public abstract String getRoomType();
}

