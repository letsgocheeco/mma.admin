package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.*;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class MainPresenter implements Presenter {
	private final View view;
    private final RoomRepository roomRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final RoomReservationCalculator roomReservationCalculator;

    public MainPresenter(View view, EventRepository eventRepository, UserRepository userRepository, RoomRepository roomRepository, RoomReservationCalculator roomReservationCalculator) {
        this.view = view;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.roomReservationCalculator = roomReservationCalculator;
    }

    @Override
    public void run() {
        this.readAllFiles();
        LocalDate date = LocalDate.now();
        this.showGrid(date);
        int input = this.getInput();
        this.displayMenu(date, input);
    }

    private void displayMenu(LocalDate initialDate, int initialInput) {
        int input = initialInput;
        LocalDate date = initialDate;
        while (input != 5) {
            switch(input) {
                case 1:
                    date = this.displayNextDay(date); break;
                case 2:
                    date = this.addReservation(); break;
                case 3:
                    this.displayReservation(); break;
                case 4:
                    this.suggestReservation(); break;
                default:
                    view.invalidInput(); break;
            }
            input = this.getInput();
        }
    }

    private void suggestReservation() {
        String[] infoReservation = view.askSuggestReservation();
        if (checkSuggestReservationFormat(infoReservation)) {
            LocalDate date = InputChecker.parseDate(infoReservation[0]);
            int nbOfPeople = Integer.parseInt(infoReservation[1]);
            LocalTime durationTime = InputChecker.parseTime(infoReservation[2]);
            Duration duration = Duration.ofHours(durationTime.getHour()).plusMinutes(durationTime.getMinute());
            var proposals = roomReservationCalculator.proposeRoomReservations(roomRepository.getRooms(), eventRepository.getEvents(), date, duration, nbOfPeople);
            displayProposals(proposals);
        }

    }

    private void displayProposals(List<RoomProposal> proposals) {
        for (var proposal : proposals) {
            String[] infoProposal = new String[4];
            infoProposal[0] = proposal.getRoomId();
            infoProposal[1] = proposal.getDate().toString();
            infoProposal[2] = proposal.getStart().toString();
            infoProposal[3] = proposal.getEnd().toString();
            view.displayProposal(infoProposal);
        }
    }

    private void displayReservation() {
        var event = getReservation();
        if (event == null) {
            view.noReservationFound();
            return;
        }

        String[] infoReservation = createInfoReservation(event);
        view.displayReservation(infoReservation);
    }

    private String[] createInfoReservation(Event event) {
        var user = userRepository.getUser(event.clientEmail());
        var room = roomRepository.getRoom(event.idRoom());

        return new String[] {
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

    private LocalDate displayNextDay(LocalDate initialDate) {
        var date = initialDate.plusDays(1);
        this.showGrid(date);
        return date;
    }

    private LocalDate addReservation() {
        String[] infoReservation = view.askNewReservation();
        if (!isReservationValid(infoReservation)) {
            return LocalDate.now();
        }

        LocalDate date = InputChecker.parseDate(infoReservation[2]);
        LocalTime start = InputChecker.parseTime(infoReservation[3]);
        LocalTime end = InputChecker.parseTime(infoReservation[4]);
        String roomId = infoReservation[0];
        String clientEmail = userRepository.getEmail(infoReservation[1]);
        String title = infoReservation[5];

        eventRepository.addEvent(title, date, start, end, roomId, clientEmail);
        view.eventWasAdded();
        showGrid(date);

        return date;
    }

    private boolean isReservationValid(String[] infoReservation) {
        return checkNewReservationFormat(infoReservation) && checkNewReservationError(infoReservation);
    }

    private boolean checkSuggestReservationFormat(String[] infoReservation) {
        return check(InputChecker.checkDate(infoReservation[0]), view::invalidDate) &&
                check(InputChecker.checkNumberOfPeople(infoReservation[1]), view::invalidNumberOfPeople) &&
                check(InputChecker.checkEstimatedLength(infoReservation[2]), view::invalidEstimatedLength);
    }

    private boolean checkReservationFormat(String[] infoReservation) {
        return check(InputChecker.checkDate(infoReservation[0]), view::invalidDate) &&
                check(InputChecker.checkRoomId(roomRepository.getRooms(), infoReservation[1]), view::invalidRoomId) &&
                check(InputChecker.checkTime(infoReservation[2]), view::invalidTime);
    }

    private boolean checkNewReservationError(String[] infoReservation) {
        return check(InputChecker.checkRoomAvaliable(eventRepository.getEvents(), infoReservation), view::roomIsNotAvaliable) &&
                check(InputChecker.checkRoomCapacity(roomRepository.getRooms(), infoReservation), view::roomCapacityIsTooLow);
    }

    private boolean checkNewReservationFormat(String[] infoReservation) {
        return check(InputChecker.checkRoomId(roomRepository.getRooms(), infoReservation[0]), view::invalidRoomId) &&
                check(InputChecker.checkClientId(userRepository.getUsers(), infoReservation[1]), view::invalidClientId) &&
                check(InputChecker.checkDate(infoReservation[2]), view::invalidDate) &&
                check(InputChecker.checkStartTimeAndEndTime(infoReservation[2], infoReservation[3], infoReservation[4]), view::invalidTime) &&
                check(InputChecker.checkNumberOfPeople(infoReservation[6]), view::invalidNumberOfPeople);
    }

    private boolean check(boolean condition, Runnable onError) {
        if (!condition) {
            onError.run();
            return false;
        }
        return true;
    }

    private void readAllFiles() {
        eventRepository.writeCalendarIfNotExists();
        eventRepository.readEventsFromCalendar();
        roomRepository.readRoomsFromFile();
        userRepository.readUsersFromFile();
    }

    private void showGrid(LocalDate date) {
        final int nbTimeSlots = 18;

        var rooms = roomRepository.getRooms();

        String[][] grid = new String[rooms.size()+1][nbTimeSlots];
        LocalTime[] timeSlots = getTimeSlots();

        grid[0] = new String[]{"Salle", "8H", "8H30", "9H", "9H30", "10H", "10H30", "11H", "11H30", "12H", "12H30", "13H", "13H30", "14H", "14H30", "15H", "15H30", "16H", "16H30"};
        for (int i = 1; i <= rooms.size(); i++) {
            var room = rooms.get(i-1);
            grid[i][0] = room.id();
            for (int j = 1; j < nbTimeSlots; j++) {
                grid[i][j] = eventRepository.eventAt(date, timeSlots[j-1], room.id()) ? "X" : "";
            }
        }
        view.displayGrid(grid, date.toString());
    }

    private LocalTime[] getTimeSlots() {
        LocalTime[] timeSlots = new LocalTime[18];
        int index = 0;
        for (int hour = 8; hour <= 16; hour++) {
            timeSlots[index++] = LocalTime.of(hour, 0);
            timeSlots[index++] = LocalTime.of(hour, 30);
        }
        return timeSlots;
    }

    private int getInput() {
        int input = 0;
        try {
            input = Integer.parseInt(view.displayMenu());
        } catch(NumberFormatException ignored) {

        }
        return input;
    }

}
