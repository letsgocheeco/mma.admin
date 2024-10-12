package org.helmo.mma.admin.infrastructures;

import org.helmo.mma.admin.domains.FileAdministrator;
import net.fortuna.ical4j.model.Calendar;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class ICalAdministrator implements FileAdministrator {

    private final Calendar calendar;
    private final String calPath;

    public ICalAdministrator(String calPath, Calendar calendar) {
        this.calendar = calendar;
        this.calPath = calPath;
    }

    @Override
    public void readFiles() {

    }

    @Override
    public void writeFiles() {

    }
}
