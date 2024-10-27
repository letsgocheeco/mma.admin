package org.helmo.mma.admin.domains;

/**
 * Représente une salle avec un identifiant, un nom et une capacité.
 *
 * @param id       l'identifiant unique de la salle
 * @param name     le nom de la salle
 * @param capacity la capacité d'accueil de la salle
 */
public record Room(String id, String name, int capacity) {
}
