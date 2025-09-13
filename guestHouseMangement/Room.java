package guestHouseMangement;

import java.util.Optional;

public final class Room {
    private final int number;
    private final RoomType type;
    private Optional<Reservation> reservation = Optional.empty();
    private Optional<Guest> occupant = Optional.empty();

    public Room(int number, RoomType type) {
        this.number = number;
        this.type = type;
    }

    public int number() { return number; }
    public RoomType type() { return type; }
    public Optional<Guest> currentOccupant() { return occupant; }
    public boolean isAvailable() { return reservation.isEmpty(); }

    public void allocate(Reservation r) {
        if (reservation.isPresent()) throw new IllegalStateException("Room already reserved");
        reservation = Optional.of(r);
    }
    


    public void deallocate() { reservation = Optional.empty(); occupant = Optional.empty(); }
    public void checkIn(Guest g) {
        if (reservation.isEmpty()) throw new IllegalStateException("No reservation");
        occupant = Optional.of(g);
    }
    public void checkOut() { occupant = Optional.empty(); }


}




