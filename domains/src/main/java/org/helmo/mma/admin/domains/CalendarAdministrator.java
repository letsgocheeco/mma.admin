package org.helmo.mma.admin.domains;

import java.util.List;

public interface CalendarAdministrator {

    List<Event> readFile();
    void writeFile(List<Event> events);
    void writeCalendarIfNotExists();
}
