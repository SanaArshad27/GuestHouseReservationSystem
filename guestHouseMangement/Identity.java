package guestHouseMangement;

public final class Identity {
    private final String id;

    public Identity(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Identity cannot be blank");
        this.id = id;
    }

    @Override
    public String toString() { return id; }
}


