package org.helmo.mma.admin.infrastructures;

import java.time.LocalDate;
import java.time.LocalTime;

public record EventDto(int id, String title, LocalDate date, LocalTime start, LocalTime end, String idRoom, String idUser) {
}
