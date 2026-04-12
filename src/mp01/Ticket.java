package mp01;

class Ticket extends PersistantObject {

    private final TicketType type;
    private final double discount;
    private Employee inspector;

    public Ticket(TicketType type) {
        this(type, 1);
    }

    public Ticket(TicketType type, float discount) {
        super();
        if (discount > 1 || discount < 0)
            throw new InvalidDataException("Discount can't be negative and less than 1.", String.valueOf(discount));

        this.type = type;
        this.discount = discount;
    }

    double price() {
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

    void setInspector(Employee inspector) {this.inspector = inspector;}
}
