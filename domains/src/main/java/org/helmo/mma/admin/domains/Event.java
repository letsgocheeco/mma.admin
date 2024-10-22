package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;

public record Event(String title, LocalDate date, LocalTime start, LocalTime end, String idRoom, String clientEmail) {
}
