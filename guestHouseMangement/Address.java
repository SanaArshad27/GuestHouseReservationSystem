package guestHouseMangement;

public final class Address {
    private final String street;
    private final String city;
    private final String country;

    public Address(String street, String city, String country) {
        if (street == null || city == null || country == null)
            throw new IllegalArgumentException("Address fields cannot be null");
        this.street = street;
        this.city = city;
        this.country = country;
    }

    @Override
    public String toString() { return street + ", " + city + ", " + country; }
}


