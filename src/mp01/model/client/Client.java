package mp01.model.client;

import mp01.InvalidDataException;
import mp01.model.ContactDetails;
import mp01.model.PersistentObject;
import mp01.model.Ticket;
import mp01.model.TicketType;
import mp01.model.Voucher;

import java.util.ArrayList;
import java.util.List;

public class Client extends PersistentObject {

    private final ContactDetails contactDetails;
    private double balance;
    private final List<Ticket> boughtTickets;

    public static Client create(String phoneNumber, String email) {
        return new Client(ContactDetails.create(phoneNumber, email));
    }

    public static Client create(ContactDetails contactDetails) {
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

    public void addFunds(double amount) {
        if (amount <= 0)
            throw new InvalidDataException("Amount to transfer should be positive.", String.valueOf(amount));

        balance += amount;
    }

    public void addFunds(Voucher voucher) {
        if (!voucher.validToUse())
            throw new InvalidDataException("Voucher is not valid for use", voucher.toString());

        balance += voucher.value();
        voucher.setInactive();
    }

    public void purchaseTicket(TicketType ticketType) {
        var ticketPrice = Ticket.price(ticketType);
        validateCanPurchase(ticketPrice);
        var ticket = Ticket.create(ticketType);
        chargeAccountAndAddToTickets(ticket.price(), ticket);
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

    public double balance() {return balance;}

    @Override
    public String toString() {
        return "Client{ " +
                "contactDetails=" + contactDetails +
                ", balance=" + balance +
                ", tickets bought counter =" + boughtTickets.size() +
                " } ";
    }
}
