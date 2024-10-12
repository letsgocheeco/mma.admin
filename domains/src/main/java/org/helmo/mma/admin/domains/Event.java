package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;

public class Event {
    private final String title;
    private final LocalDate date;
    private final LocalTime beginning;
    private final LocalTime end;

    public Event(String title, LocalDate date, LocalTime beginning, LocalTime end) {
        this.title = title;
        this.date = date;
        this.beginning = beginning;
        this.end = end;
    }

}
