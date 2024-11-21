package org.helmo.mma.admin.domains;

import java.util.List;
import java.util.Map;

public interface EventManager {

    List<Event> read();

    void write(Event event);
}
