package guestHouseMangement;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class GuestHouseReservation_Main {

    public static void main(String[] args) {
        System.out.println("================ Guest House Reservation System ================\n");

        // Setup chain and guest houses
        GuestHouseChain chain = new GuestHouseChain(new Name("GreenStay"));

        GuestHouse maple = new GuestHouse(new Name("Maple Guest House"), 1);
        GuestHouse cedar = new GuestHouse(new Name("Cedar Guest House"), 2);

        chain.addGuestHouse(maple);
        chain.addGuestHouse(cedar);

        RoomType single = new RoomType(RoomKind.SINGLE, new BigDecimal("100"));
        RoomType dbl = new RoomType(RoomKind.DOUBLE, new BigDecimal("180"));

        maple.addRoom(new Room(101, single));
        maple.addRoom(new Room(102, single));
        maple.addRoom(new Room(201, dbl));

        cedar.addRoom(new Room(301, single));
        cedar.addRoom(new Room(302, dbl));
        cedar.addRoom(new Room(303, dbl));
        cedar.addRoom(new Room(304, single));

        // Print initial status
        System.out.println("Guest House Chain: \"" + chain + "\"");
        System.out.println("---------------------------------------------------------------");
        printGuestHouseStatus(maple);
        printGuestHouseStatus(cedar);
        System.out.println("---------------------------------------------------------------\n");

        // Guest 1: Alice
        simulateAlice(chain, maple);

        System.out.println("\n---------------------------------------------------------------\n");

        // Guest 2: Bob
        simulateBob(chain, cedar);

        System.out.println("\n---------------------------------------------------------------\n");

        // Final status
        System.out.println("Final Rooms status at all Guest Houses:");
        printGuestHouseStatus(maple);
        printGuestHouseStatus(cedar);

        System.out.println("\n================ End of Simulation ================");
    }

    private static void simulateAlice(GuestHouseChain chain, GuestHouse maple) {
        Guest alice = new Guest(new Name("Alice Brown"),
                new Address("42 River St", "Metro", "US"));
        ReserverPayer aliceReserver = new ReserverPayer(
                new Identity("R-1001"),
                new CreditCard("4111111111111111", "12/30", "ALICE BROWN")
        );

        System.out.println("Guest: " + alice.name() + ", Address: 42 River St");
        System.out.println("Reserver Payer with Credit Card: " + aliceReserver);

        LocalDate start = LocalDate.now().plusDays(3);
        LocalDate end = start.plusDays(2);

        System.out.println("\nChecking availability for Room Type: DOUBLE");
        Reservation res = chain.makeReservation(maple, aliceReserver, RoomKind.DOUBLE, start, end);
        System.out.println("Room " + res.room().number() + " is available at " + maple);

        System.out.println("\nMaking reservation for Guest: " + alice.name());
        System.out.println("Reservation Created: \n" + res.summary());
        System.out.println(" | Stay: " + res.startDate() + " to " + res.endDate());

        System.out.println("\n-- Checking In Alice --");
        chain.checkInGuest(maple, res.number(), alice);
        System.out.println(alice.name() + " checked into Room " + res.room().number());
        System.out.println("Status after check-in: CHECKED_IN");

        System.out.println("\n[Maple Guest House Status After Alice Checked In]");
        printGuestHouseStatus(maple);

        System.out.println("\n-- Checking Out Alice --");
        chain.checkOutGuest(maple, res.number());
        System.out.println("Thank you for staying with " + maple + "! We hope to see you again.");
        System.out.println(alice.name() + " checked out from Room " + res.room().number());
        System.out.println("Status after check-out: CHECKED_OUT");
    }

    private static void simulateBob(GuestHouseChain chain, GuestHouse cedar) {
        Guest bob = new Guest(new Name("Bob Smith"),
                new Address("7 Lake View", "Hilltown", "US"));
        ReserverPayer bobReserver = new ReserverPayer(
                new Identity("R-2001"),
                new CreditCard("5500000000000004", "11/29", "BOB SMITH")
        );

        System.out.println("Guest: " + bob.name() + ", Address: 7 Lake View");
        System.out.println("Reserver Payer with Credit Card: " + bobReserver);

        LocalDate start = LocalDate.now().plusDays(10);
        LocalDate end = start.plusDays(3);

        // First reservation
        System.out.println("\nChecking availability for Room Type: SINGLE");
        Reservation res1 = chain.makeReservation(cedar, bobReserver, RoomKind.SINGLE, start, end);
        System.out.println("Reservation Created: \n" + res1.summary());

        // Cancel first reservation
        System.out.println("\n-- Bob decides to cancel his reservation --");
        System.out.println(chain.cancelReservation(cedar, res1.number()));

        // Make new reservation after cancellation
        System.out.println("\n-- Bob makes a new reservation --");
        Reservation res2 = chain.makeReservation(cedar, bobReserver, RoomKind.SINGLE, start, end);
        System.out.println("New Reservation Created: \n" + res2.summary());

        // Check-in
        chain.checkInGuest(cedar, res2.number(), bob);
        System.out.println("Bob checked into Room " + res2.room().number());
    }

    private static void printGuestHouseStatus(GuestHouse gh) {
        System.out.println("\nGuest House: " + gh);
        for (Room r : gh.getRooms()) {
            String status = r.currentOccupant().map(g -> "Occupied").orElse("Available");
            System.out.println(" - Room " + r.number() + " [" + r.type().kind()
                    + " @" + r.type().costPerNight() + " USD] -> " + status);
        }
    }
}
