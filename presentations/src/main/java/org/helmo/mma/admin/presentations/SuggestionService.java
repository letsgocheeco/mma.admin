package org.helmo.mma.admin.presentations;

import org.helmo.mma.admin.domains.RoomProposal;
import org.helmo.mma.admin.domains.RoomReservationCalculator;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Service responsable de suggérer des réservations de salles en fonction des critères fournis par l'utilisateur.
 * Utilise des services de validation et de calcul pour proposer des créneaux de réservation adaptés.
 */
public class SuggestionService {

    private final ValidatorService validatorService;
    private final RoomReservationCalculator roomReservationCalculator;
    private final View view;

    /**
     * Constructeur du service de suggestion de réservation de salles.
     *
     * @param validatorService le service utilisé pour valider les informations de réservation
     * @param roomReservationCalculator le calculateur qui propose des réservations de salles
     * @param view la vue qui interagit avec l'utilisateur
     */
    public SuggestionService(ValidatorService validatorService, RoomReservationCalculator roomReservationCalculator, View view) {
        this.validatorService = validatorService;
        this.roomReservationCalculator = roomReservationCalculator;
        this.view = view;
    }

    /**
     * Suggère des réservations de salles basées sur les informations fournies par l'utilisateur.
     * La méthode interagit avec l'utilisateur pour obtenir des informations sur la réservation,
     * valide les données, puis propose des créneaux de réservation en fonction de ces informations.
     */
    public void suggestReservation() {
        String[] infoReservation = view.askSuggestReservation();
        if (validatorService.checkSuggestReservationFormat(infoReservation)) {
            LocalDate date = LocalDate.parse(infoReservation[0]);
            int nbOfPeople = Integer.parseInt(infoReservation[1]);
            LocalTime durationTime = LocalTime.parse(infoReservation[2]);
            Duration duration = Duration.ofHours(durationTime.getHour()).plusMinutes(durationTime.getMinute());
            var proposals = roomReservationCalculator.proposeRoomReservations(date, duration, nbOfPeople);
            displayProposals(proposals);
        }
    }

    /**
     * Affiche les propositions de réservation à l'utilisateur.
     *
     * @param proposals la liste des propositions de réservation à afficher
     */
    private void displayProposals(List<RoomProposal> proposals) {
        for (var proposal : proposals) {
            String[] infoProposal = new String[4];
            infoProposal[0] = proposal.room().id();
            infoProposal[1] = proposal.date().toString();
            infoProposal[2] = proposal.start().toString();
            infoProposal[3] = proposal.end().toString();
            view.displayProposal(infoProposal);
        }
    }

}
