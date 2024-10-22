package org.helmo.mma.admin.domains;

import java.time.LocalTime;

public record Slot(LocalTime start, LocalTime end) {
}
