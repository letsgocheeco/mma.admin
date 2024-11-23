package org.helmo.mma.admin.domains;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un référentiel de salles, permettant de lire et de gérer
 * des données de salles à partir d'un administrateur de fichiers.
 */
public class RoomService {
    private final RoomReader roomReader;
    private final List<Room> rooms;

    /**
     * Constructeur pour initialiser le référentiel de salles.
     *
     * @param roomReader l'administrateur de fichiers utilisé pour lire les données des salles
     */
    public RoomService(RoomReader roomReader) {
        this.roomReader = roomReader;
        this.rooms = this.roomReader.read();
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
        return this.rooms.stream()
                .filter(room -> room.id().equals(id))
                .findFirst()
                .orElse(null);
    }
}
