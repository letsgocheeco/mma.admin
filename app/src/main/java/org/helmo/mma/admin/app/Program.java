package org.helmo.mma.admin.app;

import org.helmo.mma.admin.domains.*;
import org.helmo.mma.admin.infrastructures.CSVAdministrator;
import org.helmo.mma.admin.infrastructures.ICalAdministrator;
import org.helmo.mma.admin.presentations.ErrorView;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.views.MainErrorView;
import org.helmo.mma.admin.views.MainView;

/**
 * Point d'entrée principal de l'application de gestion des réunions.
 * Initialise les composants nécessaires et lance l'interface de l'application.
 */
public class Program {

    /**
     * Démarre l'application avec le chemin des fichiers de configuration en argument.
     *
     * @param args le chemin de base vers les fichiers <code>users.csv</code>, <code>rooms.csv</code> et <code>calendar.ics</code>
     */
    public static void main(String[] args) {

        if (args.length == 0 || args[0] == null) {
            new MainPresenter(new MainErrorView()).noArgumentsFound();
            System.exit(0);
        }

        String basePath = args[0];
        String userPath = basePath + "/users.csv";
        String roomPath = basePath + "/rooms.csv";
        String calendarPath = basePath + "/calendar.ics";

        FileAdministrator csvAdmin = new CSVAdministrator(userPath, roomPath);
        CalendarAdministrator icalAdmin = new ICalAdministrator(calendarPath);

        var eventRepository = new EventRepository(icalAdmin);
        var roomRepository = new RoomRepository(csvAdmin);

        new MainPresenter(new MainView(), new MainErrorView(), eventRepository, new UserRepository(csvAdmin), roomRepository, new RoomReservationCalculator(eventRepository, roomRepository)).run();
    }
}
