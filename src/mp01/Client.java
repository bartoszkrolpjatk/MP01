package mp01;

import java.util.ArrayList;
import java.util.List;

class Client extends PersistentObject {

    private final ContactDetails contactDetails;
    private double balance;
    private final List<Ticket> boughtTickets;

    static Client create(String phoneNumber, String email) {
        return new Client(ContactDetails.create(phoneNumber, email));
    }

    static Client create(ContactDetails contactDetails) {
        if (contactDetails == null)
            throw new InvalidDataException("Contact details null!", "null");
        return new Client(contactDetails);
    }

    protected Client(ContactDetails contactDetails) {
        super();
        this.contactDetails = contactDetails;
        this.balance = 0;
        this.boughtTickets = new ArrayList<>();
    }

    void addFunds(double amount) {
        if (amount <= 0)
            throw new InvalidDataException("Amount to transfer should be positive.", String.valueOf(amount));

        balance += amount;
    }

    void addFunds(Voucher voucher) {
        if (!voucher.validToUse())
            throw new InvalidDataException("Voucher is not valid for use", voucher.toString());

        balance += voucher.value();
        voucher.setInactive();
    }

    void purchaseTicket(TicketType ticketType) {
        var ticket = Ticket.create(ticketType);
        var ticketPrice = ticket.price();
        validateCanPurchase(ticketPrice);
        chargeAccountAndAddToTickets(ticketPrice, ticket);
    }

    protected void chargeAccountAndAddToTickets(double price, Ticket ticket) {
        balance -= price;
        boughtTickets.add(ticket);
    }

    protected void validateCanPurchase(double ticketPrice) {
        if (ticketPrice > balance)
            throw new InvalidDataException("Balance too low to buy ticket!", String.valueOf(balance));
    }

    ContactDetails contactDetails() {return contactDetails;}

    double balance() {return balance;}
}
