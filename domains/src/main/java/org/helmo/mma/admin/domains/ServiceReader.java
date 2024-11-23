package org.helmo.mma.admin.domains;

import java.util.List;

/**
 * Représente un lecteur pour récupérer des informations sur les services.
 * Cette interface fournit une méthode pour lire une liste d'objets {@link Service}.
 */
public interface ServiceReader {

    /**
     * Lit et récupère une liste d'objets {@link Service}.
     *
     * @return une liste d'instances de {@link Service}, ou une liste vide si aucun service n'est disponible.
     */
    List<Service> read();
}
