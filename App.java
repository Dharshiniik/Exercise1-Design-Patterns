import java.util.Scanner;
import manager.OfficeManager;
import model.Room;
import observer.LightSensor;
import observer.AcSensor;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OfficeManager manager = OfficeManager.getInstance();

        System.out.println("=== Smart Office Facility Console ===");

        while (true) {
            System.out.print("\nEnter command: ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) break;

            String[] parts = input.split(" ");

            try {
                if (parts[0].equalsIgnoreCase("config") && parts[1].equalsIgnoreCase("room")) {
                    if (parts[2].equalsIgnoreCase("count") && parts.length == 4) {
                        int count = Integer.parseInt(parts[3]);
                        manager.configureRooms(count);
                        // Attach sensors
                        for (Room r : manager.getRooms()) {
                            r.attachObserver(new LightSensor());
                            r.attachObserver(new AcSensor());
                        }
                    } else if (parts[2].equalsIgnoreCase("max") && parts[3].equalsIgnoreCase("capacity") && parts.length == 6) {
                        int roomNo = Integer.parseInt(parts[4]);
                        int cap = Integer.parseInt(parts[5]);
                        if (cap <= 0) {
                            System.out.println("Invalid capacity. Please enter a valid positive number.");
                        } else {
                            manager.setRoomCapacity(roomNo, cap);
                        }
                    }
                } else if (parts[0].equalsIgnoreCase("add") && parts[1].equalsIgnoreCase("occupant")) {
                    int roomNo = Integer.parseInt(parts[2]);
                    int count = Integer.parseInt(parts[3]);
                    Room r = manager.getRoom(roomNo);
                    if (r == null) {
                        System.out.println("Room " + roomNo + " does not exist.");
                    } else {
                        r.addOccupants(count);
                    }
                } else if (parts[0].equalsIgnoreCase("block") && parts[1].equalsIgnoreCase("room")) {
                    int roomNo = Integer.parseInt(parts[2]);
                    String time = parts[3];
                    int duration = Integer.parseInt(parts[4]);
                    Room r = manager.getRoom(roomNo);
                    if (r == null) {
                        System.out.println("Room " + roomNo + " does not exist.");
                    } else {
                        r.bookRoom(time, duration);
                    }
                } else if (parts[0].equalsIgnoreCase("cancel") && parts[1].equalsIgnoreCase("room")) {
                    int roomNo = Integer.parseInt(parts[2]);
                    Room r = manager.getRoom(roomNo);
                    if (r == null) {
                        System.out.println("Room " + roomNo + " does not exist.");
                    } else {
                        r.cancelBooking();
                    }
                } else if (parts[0].equalsIgnoreCase("room") && parts[1].equalsIgnoreCase("status")) {
                    int roomNo = Integer.parseInt(parts[2]);
                    Room r = manager.getRoom(roomNo);
                    if (r == null) {
                        System.out.println("Room " + roomNo + " does not exist.");
                    } else {
                        r.printStatus();
                    }
                } else {
                    System.out.println("Invalid command. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid room number. Please enter a valid number.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Incomplete command. Please try again.");
            }
        }

        sc.close();
        System.out.println("Exiting Smart Office Facility Console.");
    }
}
