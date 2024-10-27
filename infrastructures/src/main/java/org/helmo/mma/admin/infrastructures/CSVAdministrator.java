package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.*;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Administrateur de fichiers CSV pour la gestion des utilisateurs et des salles.
 *
 * <p>La classe {@code CSVAdministrator} permet de lire et d'écrire des fichiers CSV
 * contenant des informations sur les utilisateurs et les salles.</p>
 */
public class CSVAdministrator implements FileAdministrator {

    private final String userPath;
    private final String roomPath;
    private String userHeaderLine;
    private String roomHeaderLine;

    /**
     * Crée un nouvel objet {@code CSVAdministrator}.
     *
     * @param userPath le chemin du fichier CSV des utilisateurs
     * @param roomPath le chemin du fichier CSV des salles
     */
    public CSVAdministrator(String userPath, String roomPath) {
        this.userPath = userPath;
        this.roomPath = roomPath;
        this.userHeaderLine = "id,firstName,lastName,email";
        this.roomHeaderLine = "id,name,capacity";
    }

    /**
     * Lit le fichier CSV des utilisateurs et renvoie la liste des utilisateurs.
     *
     * @return une liste d'utilisateurs
     */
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

    /**
     * Analyse une ligne du fichier CSV pour créer un objet {@code User}.
     *
     * @param line la ligne à analyser
     * @return l'utilisateur créé à partir des attributs de la ligne
     */
    private User parseUser(String line) {
        String[] userAttributes = line.split(",");
        String id = userAttributes[0];
        String firstName = userAttributes[1];
        String lastName = userAttributes[2];
        String email = userAttributes[3];
        return new User(id, firstName, lastName, email);
    }

    /**
     * Lit le fichier CSV des salles et renvoie la liste des salles.
     *
     * @return une liste de salles
     */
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

    /**
     * Analyse une ligne du fichier CSV pour créer un objet {@code Room}.
     *
     * @param line la ligne à analyser
     * @return la salle créée à partir des attributs de la ligne
     */
    private Room parseRoom(String line) {
        String[] roomAttributes = line.split(",");
        String id = roomAttributes[0];
        String fullName = roomAttributes[1];
        int capacity = Integer.parseInt(roomAttributes[2]);
        return new Room(id, fullName, capacity);
    }

    /**
     * Écrit la liste des utilisateurs dans le fichier CSV.
     *
     * @param users la liste d'utilisateurs à écrire
     */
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

    /**
     * Écrit une ligne pour un utilisateur dans le fichier CSV.
     *
     * @param writer le BufferedWriter utilisé pour écrire dans le fichier
     * @param user l'utilisateur à écrire
     * @throws IOException si une erreur d'écriture se produit
     */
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

    /**
     * Écrit la liste des salles dans le fichier CSV.
     *
     * @param rooms la liste de salles à écrire
     */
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
