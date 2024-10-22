import org.helmo.mma.admin.domains.FileAdministrator;
import org.helmo.mma.admin.domains.User;
import org.helmo.mma.admin.domains.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserRepositoryTest {

    private UserRepository userRepository;
    private FileAdministrator fileAdministrator;

    @BeforeEach
    void setUp() {
        // Création d'un mock pour FileAdministrator
        fileAdministrator = mock(FileAdministrator.class);
        userRepository = new UserRepository(fileAdministrator);
    }

    @Test
    void testReadUsersFromFile_ShouldPopulateUsersList() {
        // Préparation : liste d'utilisateurs à retourner par le mock
        List<User> expectedUsers = new ArrayList<>();
        expectedUsers.add(new User("user1", "John", "Doe", "john.doe@example.com"));
        expectedUsers.add(new User("user2", "Jane", "Smith", "jane.smith@example.com"));

        // Comportement du mock
        when(fileAdministrator.readUserFile()).thenReturn(expectedUsers);

        // Action : lire les utilisateurs depuis le fichier
        userRepository.readUsersFromFile();

        // Vérification : s'assurer que la liste des utilisateurs est peuplée correctement
        List<User> actualUsers = userRepository.getUsers();
        assertEquals(expectedUsers, actualUsers);
    }

    @Test
    void testGetUsers_ShouldReturnEmptyListInitially() {
        // Action : récupérer la liste des utilisateurs
        List<User> actualUsers = userRepository.getUsers();

        // Vérification : doit retourner une liste vide au départ
        assertTrue(actualUsers.isEmpty());
    }

    @Test
    void testGetEmail_ValidId() {
        // Préparation : liste d'utilisateurs
        List<User> users = new ArrayList<>();
        users.add(new User("user1", "John", "Doe", "john.doe@example.com"));
        users.add(new User("user2", "Jane", "Smith", "jane.smith@example.com"));

        // Simuler la liste des utilisateurs dans le repository
        when(fileAdministrator.readUserFile()).thenReturn(users);
        userRepository.readUsersFromFile();

        // Action : récupérer le nom d'un utilisateur avec un ID valide
        String email = userRepository.getEmail("user1");

        // Vérification : doit retourner le nom complet
        assertEquals("john.doe@example.com", email);
    }

    @Test
    void testGetEmail_InvalidId() {
        // Préparation : liste d'utilisateurs
        List<User> users = new ArrayList<>();
        users.add(new User("user1", "John", "Doe", "john.doe@example.com"));

        // Simuler la liste des utilisateurs dans le repository
        when(fileAdministrator.readUserFile()).thenReturn(users);
        userRepository.readUsersFromFile();

        // Action : essayer de récupérer le nom d'un utilisateur avec un ID invalide
        String email = userRepository.getEmail("user2");

        // Vérification : doit retourner null
        assertNull(email);
    }
}
