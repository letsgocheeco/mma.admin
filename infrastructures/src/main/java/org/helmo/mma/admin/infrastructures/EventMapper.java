package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.domains.Service;

import java.util.ArrayList;
import java.util.List;

public class EventMapper {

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

    public EventDto mapEventDto(Event event) {
        return new EventDto(event.id(), event.title(), event.date(), event.start(), event.end(), event.idRoom(), event.idUser());
    }

    public List<EventServiceDto> mapEventServiceDtos(Event event) {
        List<EventServiceDto> eventServiceDtos = new ArrayList<>();
        for (var service : event.services()) {
            eventServiceDtos.add(new EventServiceDto(event.id(), service.id()));
        }
        return eventServiceDtos;
    }
}
