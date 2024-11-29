import org.helmo.mma.admin.domains.Service;
import org.helmo.mma.admin.domains.ServiceReader;
import org.helmo.mma.admin.domains.ServiceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ServiceServiceTest {

    private ServiceReader serviceReader;

    @BeforeEach
    public void setUp() {
        serviceReader = mock(ServiceReader.class);

    }

    @Test
    public void givenNoService_whenGetServices_thenReturnsEmptyList() {
        // Arrange
        when(serviceReader.read()).thenReturn(new ArrayList<>());

        // Act
        var serviceService = new ServiceService(serviceReader);
        var services = serviceService.getServices();

        // Assert
        assertTrue(services.isEmpty());
    }

    @Test
    public void givenServices_whenGetServices_thenReturnsServices() {
        // Arrange
        when(serviceReader.read()).thenReturn(new ArrayList<>(List.of(
                new Service(1, "Café"),
                new Service(2, "Biscuit")
        )));

        // Act
        var serviceService = new ServiceService(serviceReader);
        var services = serviceService.getServices();

        // Assert
        assertFalse(services.isEmpty());
    }

    @Test
    public void givenCorrectId_whenGetServiceDescription_thenReturnsDescription() {
        // Arrange
        when(serviceReader.read()).thenReturn(new ArrayList<>(List.of(
                new Service(1, "Café"),
                new Service(2, "Biscuit")
        )));

        // Act
        var serviceService = new ServiceService(serviceReader);
        var description1 = serviceService.getServiceDescription(1);
        var description2 = serviceService.getServiceDescription(2);

        // Assert
        assertEquals(description1, "Café");
        assertEquals(description2, "Biscuit");
    }

    @Test
    public void givenIncorrectId_whenGetServiceDescription_thenReturnsNull() {
        // Arrange
        when(serviceReader.read()).thenReturn(new ArrayList<>(List.of(
                new Service(1, "Café"),
                new Service(2, "Biscuit")
        )));

        // Act
        var serviceService = new ServiceService(serviceReader);
        var description1 = serviceService.getServiceDescription(3);

        // Assert
        assertNull(description1);
    }

}
