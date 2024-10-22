package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.*;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVAdministrator implements FileAdministrator {

    private final String userPath;
    private final String roomPath;
    private String userHeaderLine;
    private String roomHeaderLine;

    public CSVAdministrator(String userPath, String roomPath) {
        this.userPath = userPath;
        this.roomPath = roomPath;
        this.userHeaderLine = "id,firstName,lastName,email";
        this.roomHeaderLine = "id,name,capacity";
    }

    @Override
    public List<User> readUserFile() {
        List<User> users = new ArrayList<>();
        try (var reader = Files.newBufferedReader(Paths.get(userPath))) {
            this.userHeaderLine = reader.readLine();
            String line = reader.readLine();
            while(line != null) {
                users.add(parseUser(line));
                line = reader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    private User parseUser(String line) {
        String[] userAttributes = line.split(",");
        String id = userAttributes[0];
        String firstName = userAttributes[1];
        String lastName = userAttributes[2];
        String email = userAttributes[3];
        return new User(id, firstName, lastName, email);
    }

    @Override
    public List<Room> readRoomFile() {
        List<Room> rooms = new ArrayList<>();
        try (var reader = Files.newBufferedReader(Paths.get(roomPath))) {
            this.roomHeaderLine = reader.readLine();
            String line = reader.readLine();
            while(line != null) {
                rooms.add(parseRoom(line));
                line = reader.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rooms;
    }

    private Room parseRoom(String line) {
        String[] roomAttributes = line.split(",");
        String id = roomAttributes[0];
        String fullName = roomAttributes[1];
        int capacity = Integer.parseInt(roomAttributes[2]);
        return new Room(id, fullName, capacity);
    }

    @Override
    public void writeUserFile(List<User> users) {
        try(var writer = Files.newBufferedWriter(Paths.get(userPath))) {
            writer.write(userHeaderLine);
            writer.newLine();
            for (var user : users) {
                writeUserFileLine(writer, user);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeUserFileLine(BufferedWriter writer, User user) throws IOException {
        writer.write(user.id());
        writer.write(',');
        writer.write(user.firstName());
        writer.write(',');
        writer.write(user.lastName());
        writer.write(',');
        writer.write(user.email());
        writer.newLine();
    }

    @Override
    public void writeRoomFile(List<Room> rooms) {
        try(var writer = Files.newBufferedWriter(Paths.get(roomPath))) {
            writer.write(roomHeaderLine);
            writer.newLine();
            for (var room : rooms) {
                writer.write(room.id());
                writer.write(',');
                writer.write(room.name());
                writer.write(',');
                writer.write(String.valueOf(room.capacity()));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
