import java.util.Scanner;

public class Hotelsys {

    Scanner sc = new Scanner(System.in);

    Hotel hotel = new Hotel();


    private void start(){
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
                    System.out.print("Enter Guest Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter room number: ");
                    int roomNumber = sc.nextInt();
                    hotel.makeReservation(name, roomNumber);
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
