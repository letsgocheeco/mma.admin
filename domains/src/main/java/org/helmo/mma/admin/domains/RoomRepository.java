package org.helmo.mma.admin.domains;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un référentiel de salles, permettant de lire et de gérer
 * des données de salles à partir d'un administrateur de fichiers.
 */
public class RoomRepository {
    private final FileAdministrator fileAdministrator;
    private List<Room> rooms;

    /**
     * Constructeur pour initialiser le référentiel de salles.
     *
     * @param fileAdministrator l'administrateur de fichiers utilisé pour lire les données des salles
     */
    public RoomRepository(FileAdministrator fileAdministrator) {
        this.fileAdministrator = fileAdministrator;
        this.rooms = new ArrayList<>();
    }

    /**
     * Lit les salles à partir d'un fichier via l'administrateur de fichiers.
     */
    public void readRoomsFromFile() {
        this.rooms = fileAdministrator.readRoomFile();
    }

    /**
     * Renvoie la liste des salles.
     *
     * @return une liste contenant toutes les salles
     */
    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }

    /**
     * Renvoie la salle correspondant à l'identifiant fourni.
     *
     * @param id l'identifiant de la salle recherchée
     * @return la salle correspondante, ou null si aucune salle ne correspond
     */
    public Room getRoom(String id) {
        for (Room room : this.rooms) {
            if (room.id().equals(id)) {
                return room;
            }
        }
        return null;
    }
}
