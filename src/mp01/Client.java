package mp01;

import java.util.LinkedList;
import java.util.List;

class Client {

    private final ContactDetails contactDetails;
    private final List<Ticket> boughtTickets;
    private double balance;

    Client(String phoneNumber, String email) {
        this(new ContactDetails(phoneNumber, email));
    }

    Client(ContactDetails contactDetails) {
        if (contactDetails == null)
            throw new InvalidDataException("Contact details null!", "null");

        this.contactDetails = contactDetails;
        this.boughtTickets = new LinkedList<>();
        this.balance = 0;
    }

    int numberOfBoughtTickets() {
        return boughtTickets.size();
    }

    void transfer(double amount) {
        if (amount <= 0)
            throw new InvalidDataException("Amount to transfer should be positive.", String.valueOf(amount));

        balance += amount;
    }

    void buyTicket(Ticket ticket) {
        var ticketPrice = ticket.calculatePrice();
        validateCanBuy(ticketPrice);
        changeBalanceAndAddTicket(ticket, ticketPrice);
    }

    protected void changeBalanceAndAddTicket(Ticket ticket, float price) {
        balance -= price;
        boughtTickets.add(ticket);
    }

    protected void validateCanBuy(float ticketPrice) {
        if (ticketPrice > balance)
            throw new InvalidDataException("Balance too low to buy ticket!", String.valueOf(balance));
    }

    ContactDetails contactDetails() {return contactDetails;}

    double balance() {return balance;}
}
