import java.util.ArrayList;
import java.util.List;

public class Room {

    private int roomNumber;
    private List<String> guests = new ArrayList<>();

    private static final int MAX_GUESTS = 3;

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean addGuest(String guestName) {

        if (guests.size() >= MAX_GUESTS) {
            System.out.println("Room is full");
            return false;
        }

        guests.add(guestName);
        return true;
    }

    public boolean isFull() {
        return guests.size() == MAX_GUESTS;
    }

    public List<String> getGuests() {
        return guests;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " guests: " + guests;
    }
}
