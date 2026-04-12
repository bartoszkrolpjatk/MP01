package mp01;

class Employee extends Client {
    private static final float EMPLOYEE_DISCOUNT = 0.5F;

    private final String firstName;
    private final String lastName;

    Employee(String firstName, String lastName, String phoneNumber, String email) {
        this(firstName, lastName, new ContactDetails(phoneNumber, email));
    }

    Employee(String firstName, String lastName, ContactDetails contactDetails) {
        super(contactDetails);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    void purchaseTicket(TicketType ticketType) {
        var ticket = new Ticket(ticketType, EMPLOYEE_DISCOUNT);
        var ticketPrice = ticket.price();
        validateCanPurchase(ticketPrice);
        chargeAccountAndAddToTickets(ticketPrice, ticket);
        ticket.setInspector(this);
    }

    String firstName() {return firstName;}

    String lastName() {return lastName;}
}
