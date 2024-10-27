package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Représente une proposition de salle pour un événement, incluant la salle,
 * la date, les horaires de début et de fin, ainsi qu'un score de préférence.
 */
public record RoomProposal(Room room, LocalDate date, LocalTime start, LocalTime end) {
}
