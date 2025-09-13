package guestHouseMangement;

public final class CreditCard {
    private final String number;
    private final String expiry;
    private final String holder;

    public CreditCard(String number, String expiry, String holder) {
        if (number == null || expiry == null || holder == null)
            throw new IllegalArgumentException("Credit card fields cannot be null");
        this.number = number;
        this.expiry = expiry;
        this.holder = holder;
    }

    @Override
    public String toString() {
        return number.replaceAll("\\d(?=\\d{4})", "*");
    }
}
