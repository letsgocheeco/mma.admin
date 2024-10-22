/*
 * This source file is an example
 */
package org.helmo.mma.admin.domains;

import java.util.List;

public interface FileAdministrator {
    List<Room> readRoomFile();
    List<User> readUserFile();
    void writeUserFile(List<User> users);
    void writeRoomFile(List<Room> rooms);

}
