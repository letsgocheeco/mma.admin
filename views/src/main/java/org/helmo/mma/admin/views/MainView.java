/*
 * This source file is an example
 */
package org.helmo.mma.admin.views;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MainView {
    private static final Logger LOGGER = LogManager.getLogger();

    //TODO supprime-moi, je suis un exemple
    public static void greets() {
        LOGGER.info("Bonjour de la vue");
    }
}
