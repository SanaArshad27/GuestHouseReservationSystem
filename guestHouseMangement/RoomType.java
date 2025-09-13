package guestHouseMangement;

import java.math.BigDecimal;
import java.util.Objects;

public final class RoomType {
    private final RoomKind kind;
    private final BigDecimal costPerNight;

    public RoomType(RoomKind kind, BigDecimal costPerNight) {
        this.kind = Objects.requireNonNull(kind);
        this.costPerNight = Objects.requireNonNull(costPerNight);
    }

    public RoomKind kind() { return kind; }
    public BigDecimal costPerNight() { return costPerNight; }

    @Override
    public String toString() { return kind + " @" + costPerNight + " USD"; }
}



