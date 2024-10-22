import org.helmo.mma.admin.domains.FileAdministrator;
import org.helmo.mma.admin.domains.Room;
import org.helmo.mma.admin.domains.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RoomRepositoryTest {

    private RoomRepository roomRepository;
    private FileAdministrator fileAdministrator;

    @BeforeEach
    void setUp() {
        // Création d'un mock pour FileAdministrator
        fileAdministrator = mock(FileAdministrator.class);
        roomRepository = new RoomRepository(fileAdministrator);
    }

    @Test
    void testReadRoomsFromFile_ShouldPopulateRoomsList() {
        // Préparation : liste de salles à retourner par le mock
        List<Room> expectedRooms = new ArrayList<>();
        expectedRooms.add(new Room("room1", "Conference Room", 10));
        expectedRooms.add(new Room("room2", "Meeting Room", 20));

        // Comportement du mock
        when(fileAdministrator.readRoomFile()).thenReturn(expectedRooms);

        // Action : lire les salles depuis le fichier
        roomRepository.readRoomsFromFile();

        // Vérification : s'assurer que la liste des salles est peuplée correctement
        List<Room> actualRooms = roomRepository.getRooms();
        assertEquals(expectedRooms, actualRooms);
    }

    @Test
    void testGetRooms_ShouldReturnEmptyListInitially() {
        // Action : récupérer la liste des salles
        List<Room> actualRooms = roomRepository.getRooms();

        // Vérification : doit retourner une liste vide au départ
        assertTrue(actualRooms.isEmpty());
    }
}
