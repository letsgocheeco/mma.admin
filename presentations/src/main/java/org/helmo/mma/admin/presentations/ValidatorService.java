package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.EventService;
import org.helmo.mma.admin.domains.InputValidator;
import org.helmo.mma.admin.domains.RoomService;
import org.helmo.mma.admin.domains.UserService;

/**
 * Service responsable de la validation des informations de réservation et de l'exécution des contrôles nécessaires
 * pour garantir la validité des réservations de salles, y compris la vérification des formats et des erreurs associées.
 */
public class ValidatorService {

    private final ValidationView validationView;
    private final InputValidator inputChecker;
    private final RoomService roomService;
    private final EventService eventService;
    private final UserService userService;

    /**
     * Constructeur du service de validation.
     *
     * @param errorView la vue de validation utilisée pour afficher les erreurs
     * @param eventService le service gérant les événements (réservations)
     * @param roomService le service gérant les informations des salles
     * @param userService le service gérant les informations des utilisateurs
     */
    public ValidatorService(ValidationView errorView, EventService eventService, RoomService roomService, UserService userService) {
        this.validationView = errorView;
        this.inputChecker = new InputValidator();
        this.eventService = eventService;
        this.roomService = roomService;
        this.userService = userService;
    }

    /**
     * Vérifie si une réservation est valide en fonction des informations fournies.
     *
     * @param infoReservation les informations de la réservation sous forme de tableau de chaînes
     * @return vrai si la réservation est valide, sinon faux
     */
    public boolean isReservationValid(String[] infoReservation) {
        return checkNewReservationFormat(infoReservation) && checkNewReservationError(infoReservation);
    }

    /**
     * Vérifie le format des informations de réservation suggérées par l'utilisateur.
     *
     * @param infoReservation les informations de la réservation
     * @return vrai si le format est valide, sinon faux
     */
    public boolean checkSuggestReservationFormat(String[] infoReservation) {
        return check(inputChecker.checkDate(infoReservation[0]), validationView::invalidDate) &&
                check(inputChecker.checkNumberOfPeople(infoReservation[1]), validationView::invalidNumberOfPeople) &&
                check(inputChecker.checkEstimatedLength(infoReservation[2]), validationView::invalidEstimatedLength);
    }

    /**
     * Vérifie le format des informations de réservation.
     *
     * @param infoReservation les informations de la réservation
     * @return vrai si le format est valide, sinon faux
     */
    public boolean checkReservationFormat(String[] infoReservation) {
        return check(inputChecker.checkDate(infoReservation[0]), validationView::invalidDate) &&
                check(inputChecker.checkRoomId(roomService.getRooms(), infoReservation[1]), validationView::invalidRoomId) &&
                check(inputChecker.checkTime(infoReservation[2]), validationView::invalidTime);
    }

    /**
     * Vérifie les erreurs liées aux nouvelles réservations, comme la disponibilité de la salle et la capacité de la salle.
     *
     * @param infoReservation les informations de la réservation
     * @return vrai si aucune erreur n'est détectée, sinon faux
     */
    private boolean checkNewReservationError(String[] infoReservation) {
        return check(inputChecker.checkRoomAvaliable(eventService.getEvents(), infoReservation), validationView::roomIsNotAvaliable) &&
                check(inputChecker.checkRoomCapacity(roomService.getRooms(), infoReservation), validationView::roomCapacityIsTooLow);
    }

    /**
     * Vérifie le format des nouvelles réservations, y compris la validité de la salle, de l'utilisateur, et des horaires.
     *
     * @param infoReservation les informations de la réservation
     * @return vrai si le format est valide, sinon faux
     */
    private boolean checkNewReservationFormat(String[] infoReservation) {
        return check(inputChecker.checkRoomId(roomService.getRooms(), infoReservation[0]), validationView::invalidRoomId) &&
                check(inputChecker.checkClientId(userService.getUsers(), infoReservation[1]), validationView::invalidClientId) &&
                check(inputChecker.checkDate(infoReservation[2]), validationView::invalidDate) &&
                check(inputChecker.checkStartTimeAndEndTime(infoReservation[2], infoReservation[3], infoReservation[4]), validationView::invalidTime) &&
                check(inputChecker.checkNumberOfPeople(infoReservation[6]), validationView::invalidNumberOfPeople);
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
}
