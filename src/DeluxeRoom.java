public class DeluxeRoom extends Room{
    public  DeluxeRoom(int roomNumber){
        super(roomNumber,.2000);

    }


    @Override
    public String getRoomType() {
        return "Deluxe Room";
    }
}
