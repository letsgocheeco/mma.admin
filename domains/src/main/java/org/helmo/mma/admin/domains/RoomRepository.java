package org.helmo.mma.admin.domains;

import java.util.ArrayList;
import java.util.List;

public class RoomRepository {
    private List<Room> rooms;

    public RoomRepository() {
        rooms = new ArrayList<Room>();
    }

    public void addRoom(int id, String fullName, int capacity) {
        Room newRoom = new Room(id, fullName, capacity);
        rooms.add(newRoom);
    }

    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }
}
