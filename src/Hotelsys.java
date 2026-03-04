import java.util.ArrayList;
import java.util.Scanner;

public class Hotelsys {

    Scanner sc = new Scanner(System.in);

    Hotel hotel = new Hotel();


    public void start(){
        while(true){
            System.out.println("====Grand-Budapest-Hotel==== \n" +
                    " 1) Make reservation  \n" +
                    " 2) Check availability  \n" +
                    " 3) View existing reservations \n" +
                    " 4) Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.print("Enter room number: ");
                    int roomNumber = sc.nextInt();
                    sc.nextLine(); // consume newline

                    ArrayList<String> guests = new ArrayList<>();

                    for (int i = 1; i <= 3; i++) {
                        System.out.print("Enter guest " + i + " name (or press Enter to finish): ");
                        String guest = sc.nextLine().trim();

                        if (guest.isEmpty()) break;
                        guests.add(guest);
                    }

                    if (guests.isEmpty()) {
                        System.out.println("No guests entered. Reservation canceled.");
                        break;
                    }

                    hotel.makeReservation(roomNumber, guests);
                    break;
                case 2:
                    hotel.checkAvailability();
                    break;
                case 3:
                    hotel.viewTakenRooms();
                    break;
                case 4:
                    return;
            }

        }
    }



}
