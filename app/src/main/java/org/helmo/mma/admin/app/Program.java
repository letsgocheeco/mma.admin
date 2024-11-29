package org.helmo.mma.admin.app;

import org.helmo.mma.admin.domains.*;
import org.helmo.mma.admin.infrastructures.*;
import org.helmo.mma.admin.presentations.EventPresenter;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.SuggestionService;
import org.helmo.mma.admin.presentations.ValidatorService;
import org.helmo.mma.admin.views.MainValidationView;
import org.helmo.mma.admin.views.MainView;

import java.sql.Connection;
import java.sql.SQLException;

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

        var view = new MainView();
        checkArgs(args, view);

        try (var con = new DbInit(args[0].split(";")[0], args[0].split(";")[1], args[0].split(";")[2]).init()) {

            checkConnection(con, view);

            var eventService = new EventService(new EventStorageManager(con));
            var roomService = new RoomService(new RoomDao(con));
            var userService = new UserService(new UserDao(con));
            var serviceService = new ServiceService(new ServiceDao(con));

            var validator = new ValidatorService(new MainValidationView(), eventService, roomService, userService);

            new MainPresenter(view, new EventPresenter(view, validator, serviceService, eventService, userService, roomService), new SuggestionService(validator, new RoomReservationCalculator(eventService, roomService), view)).run();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private static void checkArgs(String[] args, MainView view) {
        if (args.length != 1 || args[0] == null) {
            new MainPresenter(view).noArgumentsFound();
            System.exit(0);
        }
    }

    private static void checkConnection(Connection con, MainView view) {
        try {
            if (con == null || !con.isValid(2)) {
                new MainPresenter(view).noArgumentsFound();
                System.exit(0);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
