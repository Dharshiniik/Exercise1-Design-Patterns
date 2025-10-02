package manager;

import model.Room;
import java.util.*;
import java.util.stream.Collectors;

public class OfficeManager {
    private static OfficeManager instance;
    private List<Room> rooms;

    private OfficeManager() {
        rooms = new ArrayList<>();
    }

    public static OfficeManager getInstance() {
        if (instance == null) instance = new OfficeManager();
        return instance;
    }

    // Configure rooms
    public void configureRooms(int count) {
        rooms.clear();
        for (int i = 1; i <= count; i++) rooms.add(new Room(i));
        System.out.println("Office configured with " + count + " meeting rooms: " +
                String.join(", ",
                        rooms.stream()
                             .map(r -> "Room " + r.getRoomNumber())
                             .collect(Collectors.toList())));
    }

    // Set capacity
    public void setRoomCapacity(int roomNumber, int capacity) {
        Room room = getRoom(roomNumber);
        if (room == null) {
            System.out.println("Room " + roomNumber + " does not exist.");
        } else if (capacity <= 0) {
            System.out.println("Invalid capacity. Please enter a valid positive number.");
        } else {
            room.setMaxCapacity(capacity);
            System.out.println("Room " + roomNumber + " maximum capacity set to " + capacity + ".");
        }
    }

    public Room getRoom(int roomNumber) {
        return rooms.stream()
                .filter(r -> r.getRoomNumber() == roomNumber)
                .findFirst()
                .orElse(null);
    }

    public List<Room> getRooms() { return rooms; }
}
