package observer;

import model.Room;

public class LightSensor implements RoomObserver {
    @Override
    public void update(Room room) {
        if (room.getCurrentOccupancy() > 0)
            System.out.println("Lights turned on in Room " + room.getRoomNumber());
        else
            System.out.println("Lights turned off in Room " + room.getRoomNumber());
    }
}
