package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Présentateur principal qui gère l'interaction entre la vue et les dépôts de données.
 *
 * <p>La classe {@code MainPresenter} est responsable de la gestion des réservations
 * de salles, de la consultation des événements et de l'affichage des informations
 * à l'utilisateur via l'interface utilisateur.</p>
 */
public class MainPresenter implements Presenter {
    private final View view;
    private final ErrorView errorView;
    private final RoomRepository roomRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final RoomReservationCalculator roomReservationCalculator;

    /**
     * Crée un nouvel objet {@code MainPresenter}.
     *
     * @param mainView l'interface utilisateur pour interagir avec l'utilisateur
     * @param mainErrorView l'interface utilisateur notifiant les erreurs
     * @param eventRepository le dépôt pour gérer les événements
     * @param userRepository le dépôt pour gérer les utilisateurs
     * @param roomRepository le dépôt pour gérer les salles
     * @param roomReservationCalculator le calculateur pour gérer les réservations de salles
     */
    public MainPresenter(View mainView, ErrorView mainErrorView, EventRepository eventRepository, UserRepository userRepository, RoomRepository roomRepository, RoomReservationCalculator roomReservationCalculator) {
        this.view = mainView;
        this.errorView = mainErrorView;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.roomReservationCalculator = roomReservationCalculator;
    }

    /**
     * Crée un {@code MainPresenter} sans dépendances, utilisé pour les tests.
     *
     * @param errorView l'interface utilisateur notifiant les erreurs
     */
    public MainPresenter(ErrorView errorView) {
        this.view = null;
        this.errorView = errorView;
        this.roomRepository = null;
        this.eventRepository = null;
        this.userRepository = null;
        this.roomReservationCalculator = null;
    }

    /**
     * Affiche un message lorsque aucun argument n'est trouvé.
     */
    @Override
    public void noArgumentsFound() {
        errorView.noArgumentsFound();
    }

    /**
     * Démarre l'application, lit tous les fichiers et affiche la grille des réservations.
     */
    @Override
    public void run() {
        this.readAllFiles();
        LocalDate date = LocalDate.now();
        this.showGrid(date);
        int input = this.getInput();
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
                    date = this.displayNextDay(date); break;
                case 2:
                    date = this.addReservation(); break;
                case 3:
                    this.displayReservation(); break;
                case 4:
                    this.suggestReservation(); break;
                default:
                    errorView.invalidInput(); break;
            }
            input = this.getInput();
        }
    }

    /**
     * Suggère des réservations de salles basées sur les informations fournies par l'utilisateur.
     */
    private void suggestReservation() {
        String[] infoReservation = view.askSuggestReservation();
        if (checkSuggestReservationFormat(infoReservation)) {
            LocalDate date = InputChecker.parseDate(infoReservation[0]);
            int nbOfPeople = Integer.parseInt(infoReservation[1]);
            LocalTime durationTime = InputChecker.parseTime(infoReservation[2]);
            Duration duration = Duration.ofHours(durationTime.getHour()).plusMinutes(durationTime.getMinute());
            var proposals = roomReservationCalculator.proposeRoomReservations(date, duration, nbOfPeople);
            displayProposals(proposals);
        }
    }

    /**
     * Affiche les propositions de réservation à l'utilisateur.
     *
     * @param proposals la liste des propositions de réservation à afficher
     */
    private void displayProposals(List<RoomProposal> proposals) {
        for (var proposal : proposals) {
            String[] infoProposal = new String[4];
            infoProposal[0] = proposal.room().id();
            infoProposal[1] = proposal.date().toString();
            infoProposal[2] = proposal.start().toString();
            infoProposal[3] = proposal.end().toString();
            view.displayProposal(infoProposal);
        }
    }

    /**
     * Affiche les détails d'une réservation à l'utilisateur.
     */
    private void displayReservation() {
        var event = getReservation();
        if (event == null) {
            errorView.noReservationFound();
            return;
        }

        String[] infoReservation = createInfoReservation(event);
        view.displayReservation(infoReservation);
    }

    /**
     * Crée un tableau contenant les informations d'une réservation.
     *
     * @param event l'événement à convertir en tableau d'informations
     * @return un tableau contenant les informations de la réservation
     */
    private String[] createInfoReservation(Event event) {
        var user = userRepository.getUser(event.clientEmail());
        var room = roomRepository.getRoom(event.idRoom());

        return new String[]{
                room.name(),
                event.date().toString(),
                event.start().toString(),
                event.end().toString(),
                event.title(),
                user.firstName() + " " + user.lastName(),
                user.id(),
                user.email()
        };
    }

    /**
     * Récupère une réservation en demandant des informations à l'utilisateur.
     *
     * @return l'événement correspondant à la réservation ou null si non trouvé
     */
    private Event getReservation() {
        String[] infoReservation = view.askReservation();
        if (checkReservationFormat(infoReservation)) {
            LocalDate date = InputChecker.parseDate(infoReservation[0]);
            String roomId = infoReservation[1];
            LocalTime start = InputChecker.parseTime(infoReservation[2]);
            return eventRepository.getEventAt(date, start, roomId);
        }
        return null;
    }

    /**
     * Affiche le jour suivant dans la grille des réservations.
     *
     * @param initialDate la date initiale
     * @return la nouvelle date affichée
     */
    private LocalDate displayNextDay(LocalDate initialDate) {
        var date = initialDate.plusDays(1);
        this.showGrid(date);
        return date;
    }

    /**
     * Ajoute une nouvelle réservation à l'aide des informations fournies par l'utilisateur.
     *
     * @return la date de la réservation
     */
    private LocalDate addReservation() {
        String[] infoReservation = view.askNewReservation();
        if (!isReservationValid(infoReservation)) {
            return LocalDate.now();
        }

        LocalDate date = InputChecker.parseDate(infoReservation[2]);
        Slot slot = new Slot(InputChecker.parseTime(infoReservation[3]), InputChecker.parseTime(infoReservation[4]));
        String roomId = infoReservation[0];
        String clientEmail = userRepository.getEmail(infoReservation[1]);
        String title = infoReservation[5];

        eventRepository.addEvent(title, date, slot, roomId, clientEmail);
        view.eventWasAdded();
        showGrid(date);

        return date;
    }

    /**
     * Vérifie si une réservation est valide en fonction des informations fournies.
     *
     * @param infoReservation les informations de la réservation
     * @return vrai si la réservation est valide, sinon faux
     */
    private boolean isReservationValid(String[] infoReservation) {
        return checkNewReservationFormat(infoReservation) && checkNewReservationError(infoReservation);
    }

    /**
     * Vérifie le format des informations de réservation suggérées.
     *
     * @param infoReservation les informations de réservation
     * @return vrai si le format est valide, sinon faux
     */
    private boolean checkSuggestReservationFormat(String[] infoReservation) {
        return check(InputChecker.checkDate(infoReservation[0]), errorView::invalidDate) &&
                check(InputChecker.checkNumberOfPeople(infoReservation[1]), errorView::invalidNumberOfPeople) &&
                check(InputChecker.checkEstimatedLength(infoReservation[2]), errorView::invalidEstimatedLength);
    }

    /**
     * Vérifie le format des informations de réservation.
     *
     * @param infoReservation les informations de réservation
     * @return vrai si le format est valide, sinon faux
     */
    private boolean checkReservationFormat(String[] infoReservation) {
        return check(InputChecker.checkDate(infoReservation[0]), errorView::invalidDate) &&
                check(InputChecker.checkRoomId(roomRepository.getRooms(), infoReservation[1]), errorView::invalidRoomId) &&
                check(InputChecker.checkTime(infoReservation[2]), errorView::invalidTime);
    }

    /**
     * Vérifie les erreurs liées aux nouvelles réservations.
     *
     * @param infoReservation les informations de réservation
     * @return vrai si aucune erreur n'est détectée, sinon faux
     */
    private boolean checkNewReservationError(String[] infoReservation) {
        return check(InputChecker.checkRoomAvaliable(eventRepository.getEvents(), infoReservation), errorView::roomIsNotAvaliable) &&
                check(InputChecker.checkRoomCapacity(roomRepository.getRooms(), infoReservation), errorView::roomCapacityIsTooLow);
    }

    /**
     * Vérifie le format des nouvelles réservations.
     *
     * @param infoReservation les informations de réservation
     * @return vrai si le format est valide, sinon faux
     */
    private boolean checkNewReservationFormat(String[] infoReservation) {
        return check(InputChecker.checkRoomId(roomRepository.getRooms(), infoReservation[0]), errorView::invalidRoomId) &&
                check(InputChecker.checkClientId(userRepository.getUsers(), infoReservation[1]), errorView::invalidClientId) &&
                check(InputChecker.checkDate(infoReservation[2]), errorView::invalidDate) &&
                check(InputChecker.checkStartTimeAndEndTime(infoReservation[2], infoReservation[3], infoReservation[4]), errorView::invalidTime) &&
                check(InputChecker.checkNumberOfPeople(infoReservation[6]), errorView::invalidNumberOfPeople);
    }

    /**
     * Vérifie une condition et exécute une action en cas d'erreur.
     *
     * @param condition la condition à vérifier
     * @param onError l'action à exécuter si la condition est fausse
     * @return vrai si la condition est vraie, sinon faux
     */
    private boolean check(boolean condition, Runnable onError) {
        if (!condition) {
            onError.run();
            return false;
        }
        return true;
    }

    /**
     * Lit tous les fichiers nécessaires au démarrage de l'application.
     */
    private void readAllFiles() {
        eventRepository.writeCalendarIfNotExists();
        eventRepository.readEventsFromCalendar();
        roomRepository.readRoomsFromFile();
        userRepository.readUsersFromFile();
    }

    /**
     * Affiche la grille des réservations pour une date donnée.
     *
     * @param date la date pour laquelle afficher la grille
     */
    private void showGrid(LocalDate date) {
        final int nbTimeSlots = 18;

        var rooms = roomRepository.getRooms();

        String[][] grid = new String[rooms.size() + 1][nbTimeSlots];
        LocalTime[] timeSlots = getTimeSlots();

        grid[0] = new String[]{"Salle", "8H", "8H30", "9H", "9H30", "10H", "10H30", "11H", "11H30", "12H", "12H30", "13H", "13H30", "14H", "14H30", "15H", "15H30", "16H", "16H30"};
        for (int i = 1; i <= rooms.size(); i++) {
            var room = rooms.get(i - 1);
            grid[i][0] = room.id();
            for (int j = 1; j < nbTimeSlots; j++) {
                grid[i][j] = eventRepository.eventAt(date, timeSlots[j - 1], room.id()) ? "X" : "";
            }
        }
        view.displayGrid(grid, date.toString());
    }

    /**
     * Récupère les créneaux horaires disponibles pour les réservations.
     *
     * @return un tableau de créneaux horaires
     */
    private LocalTime[] getTimeSlots() {
        LocalTime[] timeSlots = new LocalTime[18];
        int index = 0;
        for (int hour = 8; hour <= 16; hour++) {
            timeSlots[index++] = LocalTime.of(hour, 0);
            timeSlots[index++] = LocalTime.of(hour, 30);
        }
        return timeSlots;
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
