package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.Event;
import org.helmo.mma.admin.domains.EventManager;
import org.helmo.mma.admin.domains.Service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class EventStorageManager implements EventManager {

    private final Connection con;
    private final EventDao eventDao;
    private final ServiceDao serviceDao;
    private final EventServiceDao eventServiceDao;
    private final EventMapper eventMapper;

    public EventStorageManager(Connection con) {
        this.con = con;
        this.eventDao = new EventDao(con);
        this.serviceDao = new ServiceDao(con);
        this.eventServiceDao = new EventServiceDao(con);
        this.eventMapper = new EventMapper();
    }

    public void beginTransaction() {
        try {
            con.setAutoCommit(false);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void commitTransaction() {
        try {
            con.commit();
            con.setAutoCommit(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void rollbackTransaction() {
        try {
            con.rollback();
            con.setAutoCommit(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Event> read() {
        List<EventDto> events = eventDao.findAll();
        List<EventServiceDto> eventsServices = eventServiceDao.findAll();
        List<Service> existingServices = serviceDao.read();
        return eventMapper.mapDtoToEvent(events, eventsServices, existingServices);
    }

    @Override
    public void write(Event event) {
        var dtoEvent = eventMapper.mapEventDto(event);
        var dtoEventServices = eventMapper.mapEventServiceDtos(event);
        try {
            beginTransaction();
            eventDao.insert(dtoEvent);
            for (var service : dtoEventServices) {
                eventServiceDao.insert(service.idReservation(), service.idService());
            }
            commitTransaction();
        } catch (Exception e) {
            rollbackTransaction();
            e.printStackTrace();
        }
    }
}
