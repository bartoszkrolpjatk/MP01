package mp01.model;

import mp01.InvalidDataException;
import mp01.model.client.Employee;

public class Ticket extends PersistentObject {

    private final TicketType type;
    private final double discount;
    private Employee inspector;

    public static Ticket create(TicketType type, double discount) {
        if (discount > 1 || discount < 0)
            throw new InvalidDataException("Discount can't be negative and greater than 1.", String.valueOf(discount));
        return new Ticket(type, discount);
    }

    public static Ticket create(TicketType type) {
        return new Ticket(type, 1);
    }

    private Ticket(TicketType type, double discount) {
        super();
        this.type = type;
        this.discount = discount;
    }

    public double price() {
        return getBasePrice(type) * discount;
    }

    private double getBasePrice(TicketType ticketType) {
        return switch (ticketType) {
            case MINUTE_20 -> 3.4;
            case MINUTE_75 -> 4.4;
            case DAY_1 -> 10.5;
            case DAY_3 -> 15;
            case MONTH_1 -> 50;
            case MONTH_3 -> 150;
        };
    }

    public void setInspector(Employee inspector) {this.inspector = inspector;}
}
