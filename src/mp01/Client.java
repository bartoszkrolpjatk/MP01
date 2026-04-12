package mp01;

class Client {

    private final ContactDetails contactDetails;
    private double balance;

    Client(String phoneNumber, String email) {
        this(new ContactDetails(phoneNumber, email));
    }

    Client(ContactDetails contactDetails) {
        if (contactDetails == null)
            throw new InvalidDataException("Contact details null!", "null");

        this.contactDetails = contactDetails;
        this.balance = 0;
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
        var ticket = new Ticket(ticketType);
        var ticketPrice = ticket.price();
        validateCanBuy(ticketPrice);
        chargeAccount(ticketPrice);
    }

    protected void chargeAccount(double price) {
        balance -= price;
    }

    protected void validateCanBuy(double ticketPrice) {
        if (ticketPrice > balance)
            throw new InvalidDataException("Balance too low to buy ticket!", String.valueOf(balance));
    }

    ContactDetails contactDetails() {return contactDetails;}

    double balance() {return balance;}
}
