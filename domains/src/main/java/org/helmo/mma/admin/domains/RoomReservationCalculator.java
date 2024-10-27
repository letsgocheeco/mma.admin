package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
import java.util.*;

/**
 * Calcule les propositions de réservation de salles en fonction des
 * disponibilités des salles, des événements existants et des critères
 * de réservation.
 */
public class RoomReservationCalculator {
    private final EventRepository eventRepository;
    private final RoomRepository roomRepository;

    /**
     * Constructeur de la classe {@link RoomReservationCalculator}.
     *
     * <p>Ce constructeur initialise une nouvelle instance de {@link RoomReservationCalculator}
     * en lui fournissant les dépôts nécessaires pour gérer les événements et les salles.</p>
     *
     * @param eventRepository Le dépôt d'événements utilisé pour accéder et gérer les réservations d'événements.
     * @param roomRepository  Le dépôt de salles utilisé pour accéder et gérer les informations sur les salles.
     */
    public RoomReservationCalculator(EventRepository eventRepository, RoomRepository roomRepository) {
        this.eventRepository = eventRepository;
        this.roomRepository = roomRepository;
    }


    /**
     * Propose des réservations de salles en fonction des salles disponibles,
     * des événements existants, d'une date, d'une durée et d'un nombre de personnes.
     *
     * @param date         la date souhaitée pour la réservation
     * @param duration     la durée de la réservation
     * @param numberOfPeople le nombre de personnes pour la réservation
     * @return une liste de propositions de réservations de salles
     */
    public List<RoomProposal> proposeRoomReservations(LocalDate date, Duration duration, int numberOfPeople) {
        Map<RoomProposal, Integer> proposals = new HashMap<>();
        int requiredSlots = (int) duration.toMinutes() / 30;

        for (int dayOffset = 0; dayOffset < 3; dayOffset++) {
            LocalDate currentDate = date.plusDays(dayOffset);
            findAvailableProposals(currentDate, date, requiredSlots, proposals, numberOfPeople);
        }

        return getTopProposals(proposals);
    }

    private void findAvailableProposals(LocalDate currentDate, LocalDate requestedDate, int requiredSlots, Map<RoomProposal, Integer> proposals, int numberOfPeople) {
        for (Room room : roomRepository.getRooms()) {
            if (room.capacity() >= numberOfPeople) {
                var slots = findSlots(room, currentDate, requiredSlots);
                for (var slot : slots) {
                    RoomProposal proposal = new RoomProposal(room, currentDate, slot.start(), slot.end());
                    int score = setScore(proposal, requestedDate, requiredSlots, numberOfPeople);
                    proposals.put(proposal, score);
                }
            }
        }
    }

    private List<RoomProposal> getTopProposals(Map<RoomProposal, Integer> proposals) {
        return proposals.entrySet().stream()
                .sorted(Map.Entry.<RoomProposal, Integer>comparingByValue().reversed()) // Sort by the value (score) in descending order
                .map(Map.Entry::getKey) // Map to RoomProposal (the key)
                .limit(5) // Limit to the top 5
                .toList(); // Collect to a List
    }


    private int setScore(RoomProposal proposal, LocalDate requestedDate, int requiredSlots, int numberOfPeople) {
        int score = 0;

        // Critère 1 : Proximité de la date souhaitée
        score += calculateDateScore(proposal, requestedDate);

        // Critère 2 : Proximité de la durée de la proposition
        score += calculateDurationScore(proposal, requiredSlots);

        // Critère 3 : Proximité de la capacité de la salle
        score += calculateCapacityScore(proposal, numberOfPeople);

        return score;
    }

    private int calculateDateScore(RoomProposal proposal, LocalDate requestedDate) {
        if (proposal.date().isEqual(requestedDate)) {
            return 1000; // Maximum si c'est le jour demandé
        }
        if (proposal.date().isEqual(requestedDate.plusDays(1))) {
            return 500; // Moins si c'est le lendemain
        }
        if (proposal.date().isEqual(requestedDate.plusDays(2))) {
            return 100; // Encore moins si c'est deux jours plus tard
        }
        return 0; // Aucun score si c'est plus de deux jours
    }

    private int calculateDurationScore(RoomProposal proposal, int requiredSlots) {
        long proposedSlots = Duration.between(proposal.start(), proposal.end()).toMinutes();
        long durationDifference = Math.abs(proposedSlots - requiredSlots);

        // Attribution de points selon la différence de durée
        if (durationDifference == 0) {
            return 1000; // Maximum si la durée est exactement celle demandée
        }
        return Math.max(1, (int)(1000.0 / durationDifference)); // Minimum score de 1 pour éviter les scores trop bas
    }

    private int calculateCapacityScore(RoomProposal proposal, int requestedCapacity) {
        int roomCapacity = proposal.room().capacity();

        // Score selon la proximité de la capacité
        if (roomCapacity == requestedCapacity) {
            return 100; // Maximum si la capacité est exactement celle demandée
        }
        if (roomCapacity > requestedCapacity) {
            return 50; // Moins si la capacité est supérieure
        }
        return 0; // Aucun score si la capacité est inférieure.
    }

    private List<Slot> findSlots(Room room, LocalDate date, int requiredSlots) {
        List<Slot> slots = new ArrayList<>();
        LocalTime start = LocalTime.of(8, 0);
        while (isOnOpeningTime(start)) {
            LocalTime end = start.plusMinutes(30);
            if (!isOccupied(room, date, start, end)) {
                end = extendSlotWhileAvailable(room, date, end);
                if (isNbSlotsMet(start, end, requiredSlots)) {
                    slots.add(new Slot(start, end));
                    start = end;
                }
            }
            start = start.plusMinutes(30);
        }
        return slots;
    }

    private LocalTime extendSlotWhileAvailable(Room room, LocalDate date, LocalTime initialEnd) {
        LocalTime end = initialEnd;
        while (isOnOpeningTime(end) && !isOccupied(room, date, end, end.plusMinutes(30))) {
            end = end.plusMinutes(30);
        }
        return end;
    }

    private static boolean isOnOpeningTime(LocalTime time) {
        return (time.isAfter(LocalTime.of(8, 0)) || time.equals(LocalTime.of(8, 0))) && time.isBefore(LocalTime.of(17, 0));
    }

    private boolean isOccupied(Room room, LocalDate date, LocalTime start, LocalTime end) {
        return eventRepository.getEvents().stream()
                .anyMatch(event -> event.date().equals(date) && event.idRoom().equals(room.id()) &&
                        start.isBefore(event.end()) && end.isAfter(event.start()));
    }

    private boolean isNbSlotsMet(LocalTime start, LocalTime end, int requiredSlots) {
        return (Duration.between(start, end).toMinutes() / 30) >= requiredSlots;
    }
}
