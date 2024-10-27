package org.helmo.mma.admin.domains;

import java.util.List;

/**
 * Interface pour gérer la lecture et l'écriture des fichiers utilisateurs et salles.
 */
public interface FileAdministrator {

    /**
     * Lit le fichier des salles et renvoie la liste des salles.
     *
     * @return la liste des salles lues depuis le fichier
     */
    List<Room> readRoomFile();

    /**
     * Lit le fichier des utilisateurs et renvoie la liste des utilisateurs.
     *
     * @return la liste des utilisateurs lue depuis le fichier
     */
    List<User> readUserFile();

    /**
     * Écrit la liste des utilisateurs dans le fichier des utilisateurs.
     *
     * @param users la liste des utilisateurs à enregistrer
     */
    void writeUserFile(List<User> users);

    /**
     * Écrit la liste des salles dans le fichier des salles.
     *
     * @param rooms la liste des salles à enregistrer
     */
    void writeRoomFile(List<Room> rooms);
}
