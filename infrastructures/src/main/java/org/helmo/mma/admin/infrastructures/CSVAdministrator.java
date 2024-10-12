package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class CSVAdministrator implements FileAdministrator {

    private final String userPath;
    private final String roomPath;
    private String userHeaderLine;
    private String roomHeaderLine;
    private final RoomRepository rooms;
    private final UserRepository users;

    public CSVAdministrator(String userPath, String roomPath, UserRepository users, RoomRepository rooms) {
        this.userPath = userPath;
        this.roomPath = roomPath;
        this.rooms = rooms;
        this.users = users;
    }

    @Override
    public void readFiles() {
        readRoomFile();
        readUserFile();
    }

    @Override
    public void writeFiles() {
        writeRoomFile();
        writeUserFile();
    }

    private void readUserFile() {
        try (var reader = Files.newBufferedReader(Paths.get(userPath))) {
            this.userHeaderLine = reader.readLine();
            String line = reader.readLine();
            while(line != null) {
                String[] userAttributes = line.split(",");
                int id = Integer.parseInt(userAttributes[0]);
                String firstName = userAttributes[1];
                String lastName = userAttributes[2];
                String email = userAttributes[3];
                this.users.addUser(id, firstName, lastName, email);
                line = reader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void readRoomFile() {
        try (var reader = Files.newBufferedReader(Paths.get(roomPath))) {
            this.roomHeaderLine = reader.readLine();
            String line = reader.readLine();
            while(line != null) {
                String[] roomAttributes = line.split(",");
                int id = Integer.parseInt(roomAttributes[0]);
                String fullName = roomAttributes[1];
                int capacity = Integer.parseInt(roomAttributes[2]);
                rooms.addRoom(id, fullName, capacity);
                line = reader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeUserFile() {
        try(var writer = Files.newBufferedWriter(Paths.get(userPath))) {
            writer.write(userHeaderLine);
            for (var room : users.getUsers()) {
                writer.write(room.id());
                writer.write(',');
                writer.write(room.firstName());
                writer.write(',');
                writer.write(room.lastName());
                writer.write(',');
                writer.write(room.email());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeRoomFile() {
        try(var writer = Files.newBufferedWriter(Paths.get(roomPath))) {
            writer.write(roomHeaderLine);
            for (var room : rooms.getRooms()) {
                writer.write(room.id());
                writer.write(',');
                writer.write(room.name());
                writer.write(',');
                writer.write(room.capacity());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
