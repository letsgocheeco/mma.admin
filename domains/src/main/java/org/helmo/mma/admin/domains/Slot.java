package org.helmo.mma.admin.domains;

import java.time.LocalTime;

/**
 * Représente un créneau horaire avec une heure de début et une heure de fin.
 *
 * <p>La classe {@code Slot} est utilisée pour définir des périodes de temps
 * lors d'une proposition de réservation, en spécifiant le début et la fin d'un
 * événement ou d'une réservation.</p>
 *
 * @param start l'heure de début du créneau
 * @param end   l'heure de fin du créneau
 */
public record Slot(LocalTime start, LocalTime end) {
}
