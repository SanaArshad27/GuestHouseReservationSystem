package guestHouseMangement;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class GuestHouseChain {
    private final Name name;
    private final List<GuestHouse> houses = new ArrayList<>();

    public GuestHouseChain(Name name) { this.name = Objects.requireNonNull(name); }
    public void addGuestHouse(GuestHouse gh) { houses.add(gh); }

    public Reservation makeReservation(GuestHouse gh, ReserverPayer rp, RoomKind kind, java.time.LocalDate start, java.time.LocalDate end) {
        return gh.makeReservation(rp, kind, start, end);
    }

    public void checkInGuest(GuestHouse gh, int resNumber, Guest g) { gh.checkIn(resNumber, g); }
    public void checkOutGuest(GuestHouse gh, int resNumber) { gh.checkOut(resNumber); }
    public String cancelReservation(GuestHouse gh, int resNumber) { return gh.cancelReservation(resNumber); }

    @Override public String toString() { return name.toString(); }
}


