package org.helmo.mma.admin.domains;

import java.time.LocalDate;
import java.time.LocalTime;

public class RoomProposal {

    private final Room room;
    private final LocalDate date;
    private final LocalTime start;
    private final LocalTime end;
    private int score;

    public RoomProposal(Room room, LocalDate date, LocalTime start, LocalTime end) {
        this.room = room;
        this.date = date;
        this.start = start;
        this.end = end;
    }

    public Room getRoom() {return room;}
    public LocalDate getDate() {return date;}
    public LocalTime getStart() {return start;}
    public LocalTime getEnd() {return end;}
    public int getScore() {return score;}
    public void setScore(int score) {this.score = score;}

    public String getRoomId() {
        return room.id();
    }

    @Override
    public String toString() {
        return "RoomProposal{" +
                "room=" + room +
                ", date=" + date +
                ", start=" + start +
                ", end=" + end +
                ", score=" + score +
                '}';
    }
}
