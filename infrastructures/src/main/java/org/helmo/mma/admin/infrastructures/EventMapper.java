package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.domains.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsable de la conversion entre les objets {@link EventDto}, {@link EventServiceDto} et les objets {@link Event}.
 * Cette classe fournit des méthodes pour transformer les données entre les différentes couches de l'application.
 */
public class EventMapper {

    /**
     * Mappe une liste d'objets {@link EventDto} et de {@link EventServiceDto} vers une liste d'objets {@link Event}.
     * Pour chaque événement, les services associés sont également mappés en fonction des identifiants de réservation et de service.
     *
     * @param eventDtos une liste d'objets {@link EventDto} contenant les informations des événements.
     * @param eventServiceDtos une liste d'objets {@link EventServiceDto} contenant les informations des services associés aux événements.
     * @param existingServices une liste d'objets {@link Service} existants qui sont potentiellement associés aux événements.
     * @return une liste d'objets {@link Event} mappés avec les services correspondants.
     */
    public List<Event> mapDtoToEvent(List<EventDto> eventDtos, List<EventServiceDto> eventServiceDtos, List<Service> existingServices) {
        List<Event> events = new ArrayList<>();
        for (var eventDto : eventDtos) {
            List<Service> eventServices = new ArrayList<>();
            for (var serviceDto : eventServiceDtos) {
                if (serviceDto.idReservation() == eventDto.id()) {
                    for (var existingService : existingServices) {
                        if (serviceDto.idService() == existingService.id()) {
                            eventServices.add(new Service(serviceDto.idService(), existingService.description()));
                        }
                    }
                }
            }
            events.add(new Event(eventDto.id(), eventDto.title(), eventDto.date(), eventDto.start(), eventDto.end(), eventDto.idRoom(), eventDto.idUser(), eventServices));
        }
        return events;
    }

    /**
     * Mappe un objet {@link Event} vers un objet {@link EventDto}.
     * Cette méthode permet de transformer un événement en un objet DTO simplifié pour la communication avec d'autres couches de l'application.
     *
     * @param event l'objet {@link Event} à mapper.
     * @return un objet {@link EventDto} représentant les informations de l'événement.
     */
    public EventDto mapEventDto(Event event) {
        return new EventDto(event.id(), event.title(), event.date(), event.start(), event.end(), event.idRoom(), event.idUser());
    }

    /**
     * Mappe les services d'un événement en une liste d'objets {@link EventServiceDto}.
     * Chaque service de l'événement est associé à un identifiant d'événement et d'identifiant de service.
     *
     * @param event l'objet {@link Event} contenant les services associés.
     * @return une liste d'objets {@link EventServiceDto} représentant les relations entre l'événement et ses services.
     */
    public List<EventServiceDto> mapEventServiceDtos(Event event) {
        List<EventServiceDto> eventServiceDtos = new ArrayList<>();
        for (var service : event.services()) {
            eventServiceDtos.add(new EventServiceDto(event.id(), service.id()));
        }
        return eventServiceDtos;
    }
}
