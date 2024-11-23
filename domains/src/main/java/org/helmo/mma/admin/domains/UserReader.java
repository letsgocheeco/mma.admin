package org.helmo.mma.admin.domains;

import java.util.List;

/**
 * Représente un lecteur pour récupérer des informations sur les utilisateurs.
 * Cette interface fournit une méthode pour lire une liste d'objets {@link User}.
 */
public interface UserReader {

    /**
     * Lit et récupère une liste d'objets {@link User}.
     *
     * @return une liste d'instances de {@link User}, ou une liste vide si aucun utilisateur n'est disponible.
     */
    List<User> read();
}
