package org.helmo.mma.admin.infrastructures;

import net.fortuna.ical4j.data.CalendarBuilder;
import net.fortuna.ical4j.data.CalendarOutputter;
import net.fortuna.ical4j.data.ParserException;
import net.fortuna.ical4j.model.*;
import net.fortuna.ical4j.model.component.VEvent;
import net.fortuna.ical4j.model.parameter.Cn;
import net.fortuna.ical4j.model.property.*;
import org.helmo.mma.admin.domains.CalendarAdministrator;
import org.helmo.mma.admin.domains.Event;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ICalAdministrator implements CalendarAdministrator {

    private final String calPath;

    public ICalAdministrator(String calPath) {
        this.calPath = calPath;
    }

    @Override
    public List<Event> readFile() {
        List<Event> events = new ArrayList<>();
        try (var fis = Files.newInputStream(Paths.get(calPath))) {
            if (fis.available() == 0) {
                return events;
            }
            CalendarBuilder builder = new CalendarBuilder();
            Calendar calendar = builder.build(fis);
            events = this.readEvents(calendar);
        } catch (IOException | ParserException e) {
            e.printStackTrace();
        }
        return events;
    }

    @Override
    public void writeFile(List<Event> events) {
        var calendar = writeEvents(events);
        try (var fos = Files.newOutputStream(Paths.get(calPath))) {
            CalendarOutputter outputter = new CalendarOutputter();
            outputter.output(calendar, fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void writeCalendarIfNotExists() {
        if (!Files.exists(Paths.get(calPath))) {
            this.writeFile(new ArrayList<Event>());
        }
    }

    private Calendar writeEvents(List<Event> events) {
        Calendar calendar = new Calendar();
        for (Event event : events) {
            VEvent vEvent = createVEvent(event);
            calendar.add(vEvent);
        }
        return calendar;
    }

    private VEvent createVEvent(Event event) {
        VEvent vEvent = new VEvent();
        vEvent.add(new Uid());
        vEvent.add(new Summary(event.title()));
        vEvent.add(new Location(event.idRoom()));
        vEvent.add(new DtStart<>(formatDateTime(event.date(), event.start())));
        vEvent.add(new DtEnd<>(formatDateTime(event.date(), event.end())));
        vEvent.add(new Organizer(event.clientEmail()));
        return vEvent;
    }

    private String formatDateTime(LocalDate date, LocalTime time) {
        ZonedDateTime zonedDateTime = date.atTime(time).atZone(ZoneId.of("UTC"));
        return zonedDateTime.format(DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss'Z'"));
    }

    private List<Event> readEvents(Calendar calendar) {
        List<Event> events = new ArrayList<>();
        for (Component component : calendar.getComponents(Component.VEVENT)) {

            VEvent event = (VEvent) component;
            String title = event.getSummary().toString().substring(17, event.getSummary().toString().indexOf(']')).trim();
            String idRoom = event.getLocation().toString().substring(18, event.getLocation().toString().indexOf(']')).trim();

            String organizerMail = getOrganizerMail(event);
            // Convert Optional<DtStart<Temporal>> to LocalDate
            LocalDate date = getDate(event);

            // Convert Optional<DtStart<Temporal>> to LocalDateTime
            LocalTime startTime = getStartTime(event);

            // Convert Optional<DtEnd<Temporal>> to LocalDateTime
            LocalTime endTime = getEndTime(event);

            // Add the event to your events collection
            events.add(new Event(title, date, startTime, endTime, idRoom, organizerMail));
        }
        return events;
    }

    private String getOrganizerMail(VEvent event) {
        Optional<Organizer> organizer = event.getOrganizer();
        return organizer.map(Organizer::getValue).orElse(null);
    }

    private String getUid(VEvent event) {
        Optional<Uid> uid = event.getUid();
        return uid.map(Uid::getValue).orElse(null);
    }

    private static LocalDate getDate(VEvent event) {
        Optional<DtStart<Temporal>> optionalStart = event.getDateTimeStart();
        if (optionalStart.isPresent()) {
            DtStart<Temporal> dtStart = optionalStart.get();
            return LocalDate.from(dtStart.getDate());
        } else {
            return null;
        }
    }

    private static LocalTime getStartTime(VEvent event) {
        Optional<DtStart<Temporal>> optionalStart = event.getDateTimeStart();
        if (optionalStart.isPresent()) {
            DtStart<Temporal> dtStart = optionalStart.get();
            return LocalTime.from(dtStart.getDate());
        } else {
            return null;
        }
    }

    private static LocalTime getEndTime(VEvent event) {
        Optional<DtEnd<Temporal>> optionalEnd = event.getDateTimeEnd();
        if (optionalEnd.isPresent()) {
            DtEnd<Temporal> dtEnd = optionalEnd.get();
            return LocalTime.from(dtEnd.getDate());
        } else {
            return null;
        }
    }
}
