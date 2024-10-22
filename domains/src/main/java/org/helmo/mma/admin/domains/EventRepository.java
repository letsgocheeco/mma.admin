package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class EventRepository {

    private final CalendarAdministrator calendarAdministrator;
    private List<Event> events;

    public EventRepository(CalendarAdministrator calendarAdministrator) {
        this.calendarAdministrator = calendarAdministrator;
        this.events = new ArrayList<>();

    }

    public void readEventsFromCalendar() {
        events = calendarAdministrator.readFile();
    }

    private void writeEventsToCalendar() { calendarAdministrator.writeFile(this.events); }

    public List<Event> getEvents() {
        return events;
    }

    public void writeCalendarIfNotExists() {
        calendarAdministrator.writeCalendarIfNotExists();
    }

    public boolean eventAt(LocalDate date, LocalTime timeSlot, String roomId) {
        for (Event event : events) {
            if (isSameDate(event, date) && isSameRoom(event, roomId) && isWithinTimeSlot(event, timeSlot)) {
                return true;
            }
        }
        return false;
    }

    public Event getEventAt(LocalDate date, LocalTime start, String roomId) {
        for (Event event : events) {
            if (isSameDate(event, date) && isSameRoom(event, roomId) && isWithinTimeSlot(event, start)) {
                return event;
            }
        }
        return null;
    }

    public void addEvent(String title, LocalDate date, LocalTime start, LocalTime end, String idRoom, String clientEmail) {
        events.add(new Event(title, date, start, end, idRoom, clientEmail));
        this.writeEventsToCalendar();
    }

    public static String generateEventId(LocalDate date, LocalTime start) {
        // Format de la date et de l'heure
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmm");
        // Combine la date et l'heure dans un format unique
        return date.format(formatter) + start.format(DateTimeFormatter.ofPattern("HHmm"));
    }

    private boolean isSameStartTime(Event event, LocalTime start) {
        return event.start().equals(start);
    }

    private boolean isSameDate(Event event, LocalDate date) {
        return event.date().equals(date);
    }

    private boolean isSameRoom(Event event, String roomId) {
        return event.idRoom().equals(roomId);
    }

    private boolean isWithinTimeSlot(Event event, LocalTime timeSlot) {
        return event.start().equals(timeSlot) || (timeSlot.isAfter(event.start()) && timeSlot.isBefore(event.end()));
    }

}
