public class Reservation {

    private String guest_name;
    private int roomNumber;

    public Reservation(String guest_name,  int roomNumber) {
        this.guest_name = guest_name;
        this.roomNumber = roomNumber;
    }

    public String getGuest_name() {
        return guest_name;
    }
    public void setGuest_name(String guest_name) {
        this.guest_name = guest_name;
    }
    public int getRoomNumber() {
        return roomNumber;
    }
    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public String toString() {
        return  "Room: " + roomNumber + " | Guest: " + guest_name;
    }

}
