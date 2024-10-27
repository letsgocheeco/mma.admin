package org.helmo.mma.admin.domains;

/**
 * Représente un utilisateur du système.
 *
 * <p>La classe {@code User} contient des informations de base sur un utilisateur,
 * telles que son identifiant, son prénom, son nom de famille et son adresse e-mail.</p>
 *
 * @param id        l'identifiant unique de l'utilisateur
 * @param firstName le prénom de l'utilisateur
 * @param lastName  le nom de famille de l'utilisateur
 * @param email     l'adresse e-mail de l'utilisateur
 */
public record User(String id, String firstName, String lastName, String email) {
}
