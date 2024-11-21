package org.helmo.mma.admin.app;

import org.helmo.mma.admin.domains.*;
import org.helmo.mma.admin.infrastructures.*;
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

        String[] dbInfo = args[0].split(";");
        var con = new DbInit(dbInfo[0], dbInfo[1], dbInfo[2]).init();

        var roomReader = new RoomDao(con);
        var userReader = new UserDao(con);
        var serviceReader = new ServiceDao(con);

        var eventManager = new EventStorageManager(con);

        var eventRepository = new EventService(eventManager);
        var roomRepository = new RoomService(roomReader);
        var userRepository = new UserService(userReader);
        var serviceRepository = new ServiceService(serviceReader);

        new MainPresenter(new MainView(), new MainErrorView(), eventRepository, userRepository, roomRepository, new RoomReservationCalculator(eventRepository, roomRepository), serviceRepository).run();
    }
}
