import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Hotel {

    private List<Integer> rooms = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
    private List<Reservation> reservations = new ArrayList<>();

    public void makeReservation(String guestName , int roomNumber) {

        boolean taken = reservations.stream()
                .anyMatch(r -> r.getRoomNumber() == roomNumber);

        if(taken){
            System.out.println("Room number " + roomNumber + " is already taken");
        }
        else {
            reservations.add(new Reservation(guestName, roomNumber));
            System.out.println("Room has been reserved");
        }

    }

    public void checkAvailability() {

        List<Integer> reservedRooms = reservations.stream()
                .map(Reservation::getRoomNumber)
                .toList();

        System.out.println("Available rooms:");
        rooms.stream()
                .filter(room -> !reservedRooms.contains(room))
                .forEach(System.out::println);

    }

    public void viewTakenRooms(){

        reservations.forEach(System.out::println);

    }

}
