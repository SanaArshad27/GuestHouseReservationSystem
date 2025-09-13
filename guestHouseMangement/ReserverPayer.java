package guestHouseMangement;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class ReserverPayer {
    private final Identity id;
    private final CreditCard card;
    private final Map<Integer, Reservation> reservations = new HashMap<>();

    public ReserverPayer(Identity id, CreditCard card) {
        this.id = Objects.requireNonNull(id);
        this.card = Objects.requireNonNull(card);
    }

    public void addReservation(Reservation r) { reservations.put(r.number(), r); }
    public void removeReservation(int number) { reservations.remove(number); }

    @Override
    public String toString() { return card.toString(); }
}


