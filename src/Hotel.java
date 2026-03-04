import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private List<Room> rooms = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Hotel() {
        // create rooms 1..10
        for (int i = 1; i <= 10; i++) {
            rooms.add(new Room(i));
        }
    }

    // Helper: find a Room object by room number
    private Room findRoom(int roomNumber) {
        return rooms.stream()
                .filter(r -> r.getRoomNumber() == roomNumber)
                .findFirst()
                .orElse(null);
    }

    public void makeReservation(int roomNumber, List<String> guestNames) {

        if (guestNames.size() > 3) {
            System.out.println("Max 3 guests per room.");
            return;
        }

        Room room = findRoom(roomNumber);
        if (room == null) {
            System.out.println("Room number " + roomNumber + " does not exist");
            return;
        }

        // since you want "enter up to 3 guests and that's it" => room must be empty
        if (!room.getGuests().isEmpty()) {
            System.out.println("Room number " + roomNumber + " is already reserved");
            return;
        }

        for (String name : guestNames) {
            room.addGuest(name);
            reservations.add(new Reservation(name, roomNumber)); // keep your log
        }

        System.out.println("Room " + roomNumber + " reserved for: " + room.getGuests());
    }

    public void checkAvailability() {

        System.out.println("Available rooms (not full):");
        rooms.stream()
                .filter(r -> r.getGuests().isEmpty())
                .map(Room::getRoomNumber)
                .forEach(System.out::println);
    }

    public void viewTakenRooms() {
        // "Taken" now means "has at least 1 guest"
        System.out.println("Taken rooms:");
        rooms.stream()
                .filter(r -> !r.getGuests().isEmpty())
                .forEach(System.out::println);
    }

    public void viewReservations() {
        // Your old behavior (prints every reservation entry)
        reservations.forEach(System.out::println);
    }
}