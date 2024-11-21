package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record Event(int id, String title, LocalDate date, LocalTime start, LocalTime end, String idRoom, String idUser, List<Service> services) {

}
