package org.helmo.mma.admin.domains;

import java.util.List;

/**
 * Représente un lecteur pour récupérer des informations sur les chambres.
 * Cette interface fournit une méthode pour lire une liste d'objets {@link Room}.
 */
public interface RoomReader {

    /**
     * Lit et récupère une liste d'objets {@link Room}.
     *
     * @return une liste d'instances de {@link Room}, ou une liste vide si aucune chambre n'est disponible.
     */
    List<Room> read();
}

