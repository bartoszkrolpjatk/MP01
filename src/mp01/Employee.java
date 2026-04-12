package mp01;

class Employee extends Client {
    private static final float EMPLOYEE_DISCOUNT = 0.5F;

    private final String firstName;
    private final String lastName;

    static Employee create(String firstName, String lastName, String phoneNumber, String email) {
        return new Employee(firstName, lastName, ContactDetails.create(phoneNumber, email));
    }

    private Employee(String firstName, String lastName, ContactDetails contactDetails) {
        super(contactDetails);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    void purchaseTicket(TicketType ticketType) {
        var ticket = Ticket.create(ticketType, EMPLOYEE_DISCOUNT);
        var ticketPrice = ticket.price();
        validateCanPurchase(ticketPrice);
        chargeAccountAndAddToTickets(ticketPrice, ticket);
        ticket.setInspector(this);
    }

    String firstName() {return firstName;}

    String lastName() {return lastName;}
}
