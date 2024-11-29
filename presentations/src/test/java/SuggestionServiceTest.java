import org.helmo.mma.admin.domains.Room;
import org.helmo.mma.admin.domains.RoomProposal;
import org.helmo.mma.admin.domains.RoomReservationCalculator;
import org.helmo.mma.admin.presentations.SuggestionService;
import org.helmo.mma.admin.presentations.ValidatorService;
import org.helmo.mma.admin.presentations.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.mockito.Mockito.*;

public class SuggestionServiceTest {

    private ValidatorService validatorService;
    private RoomReservationCalculator roomReservationCalculator;
    private View view;
    private SuggestionService suggestionService;

    @BeforeEach
    public void setUp() {
        validatorService = mock(ValidatorService.class);
        roomReservationCalculator = mock(RoomReservationCalculator.class);
        view = mock(View.class);
        suggestionService = new SuggestionService(validatorService, roomReservationCalculator, view);
    }

    @Test
    public void givenValidReservationInfo_whenSuggestReservation_thenDisplayProposals() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "25", "02:00"
        };

        var proposals = List.of(
                new RoomProposal(
                        new Room("rm1", "Room1", 20),
                        LocalDate.now().plusDays(2),
                        LocalTime.of(8,0), LocalTime.of(10,0)
        ));

        when(view.askSuggestReservation()).thenReturn(infoReservation);
        when(validatorService.checkSuggestReservationFormat(infoReservation)).thenReturn(true);
        when(roomReservationCalculator.proposeRoomReservations(any(LocalDate.class), any(Duration.class), anyInt())).thenReturn(proposals);

        // Act
        suggestionService.suggestReservation();

        // Assert
        verify(view).displayProposal(any(String[].class));
    }

    @Test
    public void giveInvalidReservationInfo_whenSuggestReservation_thenDisplayProposals() {
        // Arrange
        String[] infoReservation = {
                LocalDate.now().plusDays(2).toString(),
                "25", "02h00"
        };

        var proposals = List.of(
                new RoomProposal(
                        new Room("rm1", "Room1", 20),
                        LocalDate.now().plusDays(2),
                        LocalTime.of(8,0), LocalTime.of(10,0)
                ));

        when(view.askSuggestReservation()).thenReturn(infoReservation);
        when(validatorService.checkSuggestReservationFormat(infoReservation)).thenReturn(false);
        when(roomReservationCalculator.proposeRoomReservations(any(LocalDate.class), any(Duration.class), anyInt())).thenReturn(proposals);

        // Act
        suggestionService.suggestReservation();

        // Assert
        verify(view, never()).displayProposal(any(String[].class));
    }
}
