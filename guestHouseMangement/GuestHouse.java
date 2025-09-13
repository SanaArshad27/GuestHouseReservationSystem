package guestHouseMangement;


import java.util.*;

public final class GuestHouse {
    private final Name name;
    private final int id;
    private final List<Room> rooms = new ArrayList<>();
    private final Map<Integer, Reservation> reservations = new HashMap<>();

    public GuestHouse(Name name, int id) { this.name = name; this.id = id; }

    public void addRoom(Room r) { rooms.add(r); }
    public List<Room> getRooms() { return Collections.unmodifiableList(rooms); }

    public Reservation makeReservation(ReserverPayer rp, RoomKind kind, java.time.LocalDate start, java.time.LocalDate end) {
        Room room = rooms.stream()
                .filter(r -> r.isAvailable() && r.type().kind() == kind)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No available rooms"));
        Reservation res = new Reservation(room, rp, start, end);
        room.allocate(res);
        reservations.put(res.number(), res);
        rp.addReservation(res);
        return res;
    }

    public void checkIn(int resNumber, Guest g) {
        Reservation res = findReservation(resNumber);
        res.room().checkIn(g);
        res.setStatus(ReservationStatus.CHECKED_IN);
    }

    public void checkOut(int resNumber) {
        Reservation res = findReservation(resNumber);
        res.room().checkOut();
        res.setStatus(ReservationStatus.CHECKED_OUT);
    }

    public String cancelReservation(int reservationNumber) {
        Reservation res = reservations.remove(reservationNumber);
        if (res == null) {
            return "Reservation " + reservationNumber + " does not exist or is already cancelled.";
        }
        res.cancel();  // delegate to Reservation
        return "Reservation " + reservationNumber + " has been successfully cancelled.";
    }
    
    private Reservation findReservation(int number) {
        Reservation r = reservations.get(number);
        if (r == null) throw new IllegalArgumentException("Reservation not found: " + number);
        return r;
    }

    @Override public String toString() { return name.toString(); }
}


