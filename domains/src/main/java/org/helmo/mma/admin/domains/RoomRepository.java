package org.helmo.mma.admin.domains;

import java.util.ArrayList;
import java.util.List;

public class RoomRepository {
    private final FileAdministrator fileAdministrator;
    private List<Room> rooms;

    public RoomRepository(FileAdministrator fileAdministrator) {
        this.fileAdministrator = fileAdministrator;
        this.rooms = new ArrayList<>();
    }

    public void readRoomsFromFile() {
        this.rooms = fileAdministrator.readRoomFile();
    }

    public List<Room> getRooms() {
         return this.rooms;
    }

    public Room getRoom(String id) {
        for (Room room : this.rooms) {
            if (room.id().equals(id)) {
                return room;
            }
        }
        return null;
    }
}
