package observer;

import model.Room;

public class AcSensor implements RoomObserver {
    @Override
    public void update(Room room) {
        if (room.getCurrentOccupancy() > 0)
            System.out.println("AC turned on in Room " + room.getRoomNumber());
        else
            System.out.println("AC turned off in Room " + room.getRoomNumber());
    }
}
