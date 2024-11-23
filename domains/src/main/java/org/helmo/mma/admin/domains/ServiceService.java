package org.helmo.mma.admin.domains;

import java.util.List;

/**
 * Service qui gère les services disponibles.
 * Cette classe permet de récupérer une liste de services et d'obtenir des informations détaillées sur un service.
 */
public class ServiceService {

    private final List<Service> services;

    /**
     * Constructeur de la classe {@link ServiceService}.
     * Il initialise la liste des services en utilisant un lecteur de services {@link ServiceReader}.
     *
     * @param serviceReader le lecteur de services qui permet de récupérer la liste des services.
     */
    public ServiceService(ServiceReader serviceReader) {
        this.services = serviceReader.read();
    }

    /**
     * Récupère la liste de tous les services.
     *
     * @return une liste d'objets {@link Service}.
     */
    public List<Service> getServices() {
        return services;
    }

    /**
     * Récupère la description d'un service en fonction de son identifiant.
     *
     * @param id l'identifiant du service recherché.
     * @return la description du service si trouvé, sinon {@code null}.
     */
    public String getServiceDescription(int id) {
        for (Service service : services) {
            if (service.id() == id) {
                return service.description();
            }
        }
        return null;
    }
}
