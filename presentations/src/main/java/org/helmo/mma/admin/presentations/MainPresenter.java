package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.*;

import java.time.LocalDate;

/**
 * Présentateur principal qui gère l'interaction entre la vue et les dépôts de données.
 *
 * <p>La classe {@code MainPresenter} est responsable de la gestion des réservations
 * de salles, de la consultation des événements et de l'affichage des informations
 * à l'utilisateur via l'interface utilisateur.</p>
 */
public class MainPresenter implements Presenter {
    private final View view;
    private final EventPresenter eventPresenter;
    private final SuggestionService suggestionService;

    /** Construit le présentateur principal
     *
     * @param mainView vue
     * @param eventPresenter présentateur d'évènements
     * @param suggestionService présentateur de suggestion
     */
    public MainPresenter(View mainView, EventPresenter eventPresenter, SuggestionService suggestionService) {
        this.view = mainView;
        this.eventPresenter = eventPresenter;
        this.suggestionService = suggestionService;

    }

    /** Construit le présentateur principal uniquement à partir de la vue
     *
     * @param view vue
     */
    public MainPresenter(View view) {
        this.view = view;
        this.eventPresenter = null;
        this.suggestionService = null;
    }

    /**
     * Affiche un message lorsque aucun argument n'est trouvé.
     */
    @Override
    public void noArgumentsFound() {
        view.displayErrorMessage("Argument requis db manquant ou incorrect\n");
    }

    /**
     * Démarre l'application, lit tous les fichiers et affiche la grille des réservations.
     */
    @Override
    public void run() {
        LocalDate date = LocalDate.now();
        eventPresenter.showGrid(date);
        int input = getInput();
        this.displayMenu(date, input);
    }

    /**
     * Affiche le menu principal et gère les interactions utilisateur.
     *
     * @param initialDate la date initiale à afficher
     * @param initialInput l'entrée initiale de l'utilisateur
     */
    private void displayMenu(LocalDate initialDate, int initialInput) {
        int input = initialInput;
        LocalDate date = initialDate;
        while (input != 5) {
            switch (input) {
                case 1:
                    date = displayNextDay(date); break;
                case 2:
                    date = eventPresenter.addReservation(); break;
                case 3:
                    eventPresenter.displayReservation(); break;
                case 4:
                    suggestionService.suggestReservation(); break;
                default:
                    view.displayErrorMessage("\nChoix non valide...\n"); break;
            }
            eventPresenter.showGrid(date);
            input = this.getInput();
        }
    }

    /**
     * Affiche le jour suivant dans la grille des réservations.
     *
     * @param initialDate la date initiale
     * @return la nouvelle date affichée
     */
    private LocalDate displayNextDay(LocalDate initialDate) {
        return initialDate.plusDays(1);
    }

    /**
     * Récupère l'entrée de l'utilisateur via l'interface.
     *
     * @return l'entrée de l'utilisateur sous forme d'entier
     */
    private int getInput() {
        int input = 0;
        try {
            input = Integer.parseInt(view.displayMenu());
        } catch (NumberFormatException ignored) {
        }
        return input;
    }
}
