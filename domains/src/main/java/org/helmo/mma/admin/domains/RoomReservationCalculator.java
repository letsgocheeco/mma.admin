package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RoomReservationCalculator {

    public List<RoomProposal> proposeRoomReservations(List<Room> rooms, List<Event> events, LocalDate date, Duration duration, int numberOfPeople) {
        List<RoomProposal> proposals = new ArrayList<>();

        // Calculer le nombre de créneaux nécessaires
        int requiredSlots = (int) duration.toMinutes() / 30;

        // Vérifier la disponibilité pour les trois jours : la date demandée + 2 jours
        for (int dayOffset = 0; dayOffset < 3; dayOffset++) {
            LocalDate currentDate = date.plusDays(dayOffset);

            for (Room room : rooms) {
                // Vérifier si la salle peut accueillir le nombre de personnes
                if (room.capacity() >= numberOfPeople) {
                    // Trouver le premier créneau de disponibilité de la salle pour la date donnée
                    var slots = findSlots(room, events, currentDate, requiredSlots);

                    // Si un créneau disponible a été trouvé, créer la proposition
                    if (!slots .isEmpty()) {
                        for (var slot : slots) {
                            RoomProposal proposal = new RoomProposal(room, currentDate, slot.start(),slot.end());
                            setScore(proposal, date, duration, numberOfPeople);
                            proposals.add(proposal);
                        }
                    }
                }
            }
        }

        // Trier les propositions par score et garder uniquement les cinq meilleures
        proposals.sort(Comparator.comparingInt(RoomProposal::getScore).reversed());
        return proposals.stream().limit(5).toList(); // Retourne les cinq meilleures propositions
    }

    private void setScore(RoomProposal proposal, LocalDate requestedDate, Duration requestedDuration, int requestedCapacity) {
        int score = 0;

        // Critère 1 -> Proximité de la date souhaitée
        if (proposal.getDate().isEqual(requestedDate)) {
            score += 1000; // Score maximum si c'est le jour demandé
        } else if (proposal.getDate().isEqual(requestedDate.plusDays(1))) {
            score += 500;  // Un peu moins si c'est le lendemain
        } else if (proposal.getDate().isEqual(requestedDate.plusDays(2))) {
            score += 100;  // Encore moins si c'est deux jours plus tard
        }

        // Critère 2 -> Proximité de la durée de la proposition
        long proposedDurationInMinutes = Duration.between(proposal.getStart(), proposal.getEnd()).toMinutes();
        long requestedDurationInMinutes = requestedDuration.toMinutes();
        long durationDifference = Math.abs(proposedDurationInMinutes - requestedDurationInMinutes);

        // Attribution de points selon la différence de durée
        if (durationDifference == 0) {
            score += 1000; // Score maximum si la durée est exactement celle demandée
        } else {
            // Utiliser 10 points divisé par la différence
            score += Math.max(1, (int)(1000.0 / durationDifference)); // Minimum score de 1 pour éviter les scores trop bas
        }

        // Critère 3 -> Proximité de la capacité de la salle avec le nombre de personnes attendu
        int roomCapacity = proposal.getRoom().capacity();

        if (roomCapacity == requestedCapacity) {
            score += 100; // Score maximum si la capacité est exactement celle demandée
        } else if (roomCapacity > requestedCapacity) {
            // La salle est plus grande, mais acceptable, donc un score moyen
            score += 50;
        }

        proposal.setScore(score);
    }

    private List<Slot> findSlots(Room room, List<Event> events, LocalDate date, int requiredSlots) {
        List<Slot> slots = new ArrayList<>();
        LocalTime start = LocalTime.of(8, 0);

        while (isOnOpeningTime(start)) {
            LocalTime end = start.plusMinutes(30);

            // Vérifie si le créneau de 30 minutes est occupé
            if (!isOccupied(room, events, date, start, end)) {
                // Essaye de prolonger le créneau tant qu'il est disponible
                while (isOnOpeningTime(end) && !isOccupied(room, events, date, end, end.plusMinutes(30))) {
                    end = end.plusMinutes(30);
                }

                // Vérifie si le créneau prolongé respecte le nombre requis de slots
                if (isNbSlotsMet(start, end, requiredSlots)) {
                    slots.add(new Slot(start, end));
                    start=end;
                }
            }

            // Incrémente le start pour le prochain créneau
            start = start.plusMinutes(30);
        }
        return slots;
    }




    private static boolean isOnOpeningTime(LocalTime time) {
        return (time.isAfter(LocalTime.of(8, 0)) || time.equals(LocalTime.of(8,0)))  && time.isBefore(LocalTime.of(17, 0));
    }

    private boolean isOccupied(Room room, List<Event> events, LocalDate date, LocalTime start, LocalTime end) {
        // Vérifier si le créneau est occupé par des événements
        return events.stream()
                .anyMatch(event -> event.date().equals(date) && event.idRoom().equals(room.id()) &&
                        start.isBefore(event.end()) && end.isAfter(event.start()));
    }

    private boolean isNbSlotsMet(LocalTime start, LocalTime end, int requiredSlots) {
        return (Duration.between(start, end).toMinutes() / 30) >= requiredSlots;
    }
}
