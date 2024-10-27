package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Représente un événement avec un titre, une date, une heure de début et de fin, une salle, et l'email du client.
 *
 * @param title       le titre de l'événement
 * @param date        la date de l'événement
 * @param start       l'heure de début de l'événement
 * @param end         l'heure de fin de l'événement
 * @param idRoom      l'identifiant de la salle dans laquelle se déroule l'événement
 * @param clientEmail l'email du client associé à l'événement
 */
public record Event(String title, LocalDate date, LocalTime start, LocalTime end, String idRoom, String clientEmail) {
}
