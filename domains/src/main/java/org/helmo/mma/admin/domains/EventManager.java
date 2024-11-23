package org.helmo.mma.admin.domains;

import java.util.List;
import java.util.Map;

/** Manager d'évenements. Permet de lire et écrire les évenements de l'infrastructure
 *
 */
public interface EventManager {

    /** Lit les évenements de l'infra
     *
     * @return une liste d'Event
     */
    List<Event> read();

    /** écrit un évenement dans l'infra
     *
     * @param event
     */
    void write(Event event);
}
