package org.helmo.mma.admin.domains;

/**
 * Interface définissant le comportement d'un présentateur dans l'application.
 */
public interface Presenter {

    /**
     * Gère le cas où aucun argument n'est trouvé.
     */
    void noArgumentsFound();

    /**
     * Lance l'exécution principale du présentateur.
     */
    void run();
}
