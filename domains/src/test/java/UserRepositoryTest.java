//import org.helmo.mma.admin.domains.User;
//import org.helmo.mma.admin.domains.UserService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class UserRepositoryTest {
//
//    private UserService userRepository;
//    private FileAdministrator mockFileAdministrator;
//
//    @BeforeEach
//    void setUp() {
//        // Arrange
//        mockFileAdministrator = mock(FileAdministrator.class);
//        userRepository = new UserService(mockFileAdministrator);
//    }
//
//    @Test
//    void givenNoUsers_whenReadUsersFromFile_thenUsersListIsEmpty() {
//        // Arrange
//        when(mockFileAdministrator.readUserFile()).thenReturn(new ArrayList<>());
//
//        // Act
//        userRepository.readUsersFromFile();
//        List<User> actualUsers = userRepository.getUsers();
//
//        // Assert
//        assertNotNull(actualUsers, "Users list should not be null.");
//        assertTrue(actualUsers.isEmpty(), "Expected users list to be empty.");
//    }
//
//    @Test
//    void givenUsersInFile_whenReadUsersFromFile_thenReturnUsers() {
//        // Arrange
//        User user1 = new User("user1", "John", "Doe", "john.doe@example.com");
//        User user2 = new User("user2", "Jane", "Smith", "jane.smith@example.com");
//        List<User> expectedUsers = List.of(user1, user2);
//
//        when(mockFileAdministrator.readUserFile()).thenReturn(expectedUsers);
//
//        // Act
//        userRepository.readUsersFromFile();
//        List<User> actualUsers = userRepository.getUsers();
//
//        // Assert
//        assertEquals(expectedUsers.size(), actualUsers.size(), "Expected size of the users list to match.");
//        assertTrue(actualUsers.containsAll(expectedUsers), "Expected users to match.");
//    }
//
//    @Test
//    void givenUserExists_whenGetEmailCalled_thenReturnEmail() {
//        // Arrange
//        User user = new User("user1", "John", "Doe", "john.doe@example.com");
//        List<User> users = List.of(user);
//        when(mockFileAdministrator.readUserFile()).thenReturn(users); // Simulate loading users
//
//        // Act
//        userRepository.readUsersFromFile(); // Load users from the mock
//        String email = userRepository.getEmail("user1");
//
//        // Assert
//        assertNotNull(email, "Expected to find the email.");
//        assertEquals(user.email(), email, "Expected to find the correct email.");
//    }
//
//    @Test
//    void givenUserDoesNotExist_whenGetEmailCalled_thenReturnNull() {
//        // Arrange
//        User user = new User("user1", "John", "Doe", "john.doe@example.com");
//        List<User> users = List.of(user);
//        when(mockFileAdministrator.readUserFile()).thenReturn(users); // Simulate loading users
//
//        // Act
//        userRepository.readUsersFromFile(); // Load users from the mock
//        String email = userRepository.getEmail("user2"); // Looking for a user that does not exist
//
//        // Assert
//        assertNull(email, "Expected not to find any email with the specified user ID.");
//    }
//
//    @Test
//    void givenUserExists_whenGetUserCalled_thenReturnUser() {
//        // Arrange
//        User user = new User("user1", "John", "Doe", "john.doe@example.com");
//        List<User> users = List.of(user);
//        when(mockFileAdministrator.readUserFile()).thenReturn(users); // Simulate loading users
//
//        // Act
//        userRepository.readUsersFromFile(); // Load users from the mock
//        User foundUser = userRepository.getUser("john.doe@example.com");
//
//        // Assert
//        assertNotNull(foundUser, "Expected to find the user.");
//        assertEquals(user.id(), foundUser.id(), "Expected to find the correct user.");
//    }
//
//    @Test
//    void givenUserDoesNotExist_whenGetUserCalled_thenReturnNull() {
//        // Arrange
//        User user = new User("user1", "John", "Doe", "john.doe@example.com");
//        List<User> users = List.of(user);
//        when(mockFileAdministrator.readUserFile()).thenReturn(users); // Simulate loading users
//
//        // Act
//        userRepository.readUsersFromFile(); // Load users from the mock
//        User foundUser = userRepository.getUser("jane.smith@example.com"); // Looking for a user that does not exist
//
//        // Assert
//        assertNull(foundUser, "Expected not to find any user with the specified email.");
//    }
//}
