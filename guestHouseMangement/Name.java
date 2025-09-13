package guestHouseMangement;

public final class Name {
    private final String value;

    public Name(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("Name cannot be blank");
        this.value = value.trim();
    }

    @Override
    public String toString() { return value; }
}


