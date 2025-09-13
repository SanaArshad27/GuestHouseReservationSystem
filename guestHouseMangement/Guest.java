package guestHouseMangement;

import java.util.Objects;

public final class Guest {
    private final Name name;
    private final Address address;

    public Guest(Name name, Address address) {
        this.name = Objects.requireNonNull(name);
        this.address = Objects.requireNonNull(address);
    }

    public Name name() { return name; }

    @Override
    public String toString() { return name + ", " + address; }
}


