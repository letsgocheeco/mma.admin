package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/** Presentateur des évenements
 *
 */
public class EventPresenter {

    private final View view;
    private final ValidatorService validatorService;
    private final EventService eventService;
    private final ServiceService serviceService;
    private final UserService userService;
    private final RoomService roomService;

    /** Construit un presentateur d'évenements
     *
     * @param view Vue
     * @param validatorService service de validation
     * @param serviceService
     * @param eventService
     * @param userService
     * @param roomService
     */
    public EventPresenter(View view, ValidatorService validatorService, ServiceService serviceService, EventService eventService, UserService userService, RoomService roomService) {
        this.validatorService = validatorService;
        this.eventService = eventService;
        this.serviceService = serviceService;
        this.view = view;
        this.userService = userService;
        this.roomService = roomService;
    }

    /**
     * Ajoute une nouvelle réservation à l'aide des informations fournies par l'utilisateur.
     *
     * @return la date de la réservation
     */
    public LocalDate addReservation() {
        var stringServices = getStringServices();
        String[] infoReservation = view.askNewReservation();
        String[] reservationServices = view.askNewReservationServices(stringServices);
        if (!validatorService.isReservationValid(infoReservation)) {
            return LocalDate.now();
        }
        LocalDate date = LocalDate.parse(infoReservation[2]);
        Event ev = getNewEvent(infoReservation, reservationServices);

        eventService.addEvent(ev);
        view.eventWasAdded();
        return date;
    }

    private Event getNewEvent(String[] infoReservation, String[] reservationServices) {
        int id = eventService.getMaxId() + 1;
        String roomId = infoReservation[0];
        String userId = infoReservation[1];
        LocalDate date = LocalDate.parse(infoReservation[2]);
        LocalTime start = LocalTime.parse(infoReservation[3]);
        LocalTime end = LocalTime.parse(infoReservation[4]);
        String title = infoReservation[5];
        List<Service> services = getNewEventServices(reservationServices);
        return new Event(id, title, date, start, end, roomId, userId, services);
    }

    private List<Service> getNewEventServices(String[] reservationServices) {
        String o = "o";
        List<Service> services = new ArrayList<>();
        for (int i = 0; i < reservationServices.length; i++) {
            if (o.equalsIgnoreCase(reservationServices[i])) {
                services.add(new Service(i+1, serviceService.getServiceDescription(i+1)));
            }
        }
        return services;
    }

    private List<String> getStringServices() {
        var services = serviceService.getServices();
        List<String> stringServices = new ArrayList<>();
        for (var service : services) {
            stringServices.add(service.description());
        }
        return stringServices;
    }

    /**
     * Affiche les détails d'une réservation à l'utilisateur.
     */
    public void displayReservation() {
        String[] infoReservation = view.askReservation();
        if (!validatorService.checkReservationFormat(infoReservation)) {
            return;
        }
        try {
            var event = getDisplayEvent(infoReservation);
            String[] eventInfo = getInfoReservation(event);
            List<String> services = getDisplayEventServices(event);
            view.displayReservation(eventInfo, services);
        } catch (EventNotFoundException e) {
            view.displayErrorMessage(e.getMessage());
        }
    }

    private List<String> getDisplayEventServices(Event event) {
        List<String> servicesInfo = new ArrayList<>();
        for (var service : event.services()) {
            servicesInfo.add(service.description());
        }
        return servicesInfo;
    }

    /** Obtient l'evenement à afficher
     *
     * @param infoReservation infos de l'évenements à afficher
     * @return
     */
    private Event getDisplayEvent(String[] infoReservation) throws EventNotFoundException {
        LocalDate date = LocalDate.parse(infoReservation[0]);
        String roomId = infoReservation[1];
        LocalTime start = LocalTime.parse(infoReservation[2]);
        return eventService.getEventAt(date, start, roomId);
    }


    /**
     * Crée un tableau contenant les informations d'une réservation.
     *
     * @param event l'événement à convertir en tableau d'informations
     * @return un tableau contenant les informations de la réservation
     */
    private String[] getInfoReservation(Event event) {
        var user = userService.getUser(event.idUser());
        var room = roomService.getRoom(event.idRoom());

        return new String[]{
                room.name(),
                String.valueOf(room.capacity()),
                event.date().toString(),
                event.start().toString(),
                event.end().toString(),
                event.title(),
                user.name(),
                user.id(),
                user.email(),
        };
    }

    /**
     * Affiche la grille des réservations pour une date donnée.
     *
     * @param date la date pour laquelle afficher la grille
     */
    public void showGrid(LocalDate date) {
        final int nbTimeSlots = 18;

        var rooms = roomService.getRooms();

        String[][] grid = new String[rooms.size() + 1][nbTimeSlots];
        LocalTime[] timeSlots = getTimeSlots();

        grid[0] = new String[]{"Salle", "8H", "8H30", "9H", "9H30", "10H", "10H30", "11H", "11H30", "12H", "12H30", "13H", "13H30", "14H", "14H30", "15H", "15H30", "16H", "16H30"};
        for (int i = 1; i <= rooms.size(); i++) {
            var room = rooms.get(i - 1);
            grid[i][0] = room.id();
            for (int j = 1; j < nbTimeSlots; j++) {
                grid[i][j] = eventService.eventAt(date, timeSlots[j - 1], room.id()) ? "X" : "";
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
}
