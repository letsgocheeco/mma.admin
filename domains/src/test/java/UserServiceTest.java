import org.helmo.mma.admin.domains.User;
import org.helmo.mma.admin.domains.UserReader;
import org.helmo.mma.admin.domains.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserReader userReader;

    @BeforeEach
    void setUp() {
        // Arrange
        userReader = mock(UserReader.class);
    }

    @Test
    void givenNoUsers_whenReadUsersFromFile_thenUsersListIsEmpty() {
        // Arrange
        when(userReader.read()).thenReturn(new ArrayList<>());

        // Act
        var userService = new UserService(userReader); // implicit read
        List<User> actualUsers = userService.getUsers();

        // Assert
        assertTrue(actualUsers.isEmpty());
    }

    @Test
    void givenUsersInFile_whenReadUsersFromFile_thenReturnUsers() {
        // Arrange
        User user1 = new User("user1", "John Doe", "john.doe@example.com");
        User user2 = new User("user2", "Jane Smith","jane.smith@example.com");
        List<User> expectedUsers = List.of(user1, user2);

        when(userReader.read()).thenReturn(expectedUsers);

        // Act
        var userService =  new UserService(userReader);
        List<User> actualUsers = userService.getUsers();

        // Assert
        assertEquals(expectedUsers.size(), actualUsers.size());
        assertTrue(actualUsers.containsAll(expectedUsers));
    }

    @Test
    void givenUserExists_whenGetUserCalled_thenReturnUser() {
        // Arrange
        User user = new User("user1", "John Doe", "john.doe@example.com");
        List<User> users = List.of(user);
        when(userReader.read()).thenReturn(users); // Simulate loading users

        // Act
        var userService = new UserService(userReader);
        User foundUser = userService.getUser("user1");

        // Assert
        assertEquals(user.id(), foundUser.id());
    }

    @Test
    void givenUserDoesNotExist_whenGetUserCalled_thenReturnNull() {
        // Arrange
        User user = new User("user1", "John Doe", "john.doe@example.com");
        List<User> users = List.of(user);
        when(userReader.read()).thenReturn(users); // Simulate loading users

        // Act
        var userService = new UserService(userReader);
        User foundUser = userService.getUser("jane.smith@example.com"); // Looking for a user that does not exist

        // Assert
        assertNull(foundUser);
    }
}
