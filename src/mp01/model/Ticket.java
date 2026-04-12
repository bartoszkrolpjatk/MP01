package mp01.model;

import mp01.InvalidDataException;

public class Ticket extends PersistentObject {

    private final TicketType type;
    private final Double discount;

    public static Ticket create(TicketType type, double discount) {
        if (discount > 1 || discount < 0)
            throw new InvalidDataException("Discount can't be negative and greater than 1.", String.valueOf(discount));
        return new Ticket(type, discount);
    }

    public static Ticket create(TicketType type) {
        return new Ticket(type, null);
    }

    private Ticket(TicketType type, Double discount) {
        super();
        this.type = type;
        this.discount = discount;
    }

    public double price() {
        var discount = this.discount == null ? 1 : this.discount;
        return getBasePrice(type) * discount;
    }

    public static double price(TicketType type, double discount) {
        return getBasePrice(type) * discount;
    }

    public static double price(TicketType type) {
        return getBasePrice(type);
    }

    private static double getBasePrice(TicketType ticketType) {
        return switch (ticketType) {
            case MINUTE_20 -> 3.4;
            case MINUTE_75 -> 4.4;
            case DAY_1 -> 10.5;
            case DAY_3 -> 15;
            case MONTH_1 -> 50;
            case MONTH_3 -> 150;
        };
    }

    @Override
    public String toString() {
        return "Ticket{ " +
                "type=" + type +
                ", discount=" + (discount == null ? "no discount" : discount) +
                " } ";
    }
}
