package guestHouseMangement;

import java.time.LocalDate;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public final class Reservation {
    private static final AtomicInteger COUNTER = new AtomicInteger(1);

    private final int number;
    private final Room room;
    private final ReserverPayer reserver;
    private final LocalDate start;
    private final LocalDate end;
    private ReservationStatus status;

    public Reservation(Room room, ReserverPayer reserver, LocalDate start, LocalDate end) {
        this.number = COUNTER.getAndIncrement();
        this.room = Objects.requireNonNull(room);
        this.reserver = Objects.requireNonNull(reserver);
        this.start = Objects.requireNonNull(start);
        this.end = Objects.requireNonNull(end);
        this.status = ReservationStatus.CREATED;
    }

    public int number() { return number; }
    public Room room() { return room; }
    public ReserverPayer reserver() { return reserver; }
    public LocalDate startDate() { return start; }
    public LocalDate endDate() { return end; }
    public ReservationStatus status() { return status; }
    public void setStatus(ReservationStatus s) { this.status = s; }
    
    public void cancel() {
        reserver.removeReservation(number);   
        room.deallocate();            
        setStatus(ReservationStatus.CANCELLED);
    }

    public String summary() {
        return "Reservation#" + number + " {" + room.number() + ", type=" + room.type() +
               ", " + start + " → " + end + ", status=" + status + "}";
    }
}



