package mp01.model.client;

import mp01.model.ContactDetails;
import mp01.model.Ticket;
import mp01.model.TicketType;

public class Employee extends Client {
    private static final float EMPLOYEE_DISCOUNT = 0.5F;

    private final String firstName;
    private final String lastName;

    public static Employee create(String firstName, String lastName, String phoneNumber, String email) {
        return new Employee(firstName, lastName, ContactDetails.create(phoneNumber, email));
    }

    private Employee(String firstName, String lastName, ContactDetails contactDetails) {
        super(contactDetails);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public void purchaseTicket(TicketType ticketType) {
        var ticket = Ticket.create(ticketType, EMPLOYEE_DISCOUNT);
        var ticketPrice = ticket.price();
        validateCanPurchase(ticketPrice);
        chargeAccountAndAddToTickets(ticketPrice, ticket);
        ticket.setInspector(this);
    }

    String firstName() {return firstName;}

    String lastName() {return lastName;}
}
