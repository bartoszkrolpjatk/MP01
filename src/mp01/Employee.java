package mp01;

class Employee extends Client {

    private final String firstName;
    private final String lastName;
    private Float currentDiscount;

    Employee(String firstName, String lastName, String phoneNumber, String email) {
        this(firstName, lastName, new ContactDetails(phoneNumber, email));
    }

    Employee(String firstName, String lastName, ContactDetails contactDetails) {
        super(contactDetails);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    void buyTicket(Ticket ticket) {
        if (currentDiscount == null) {
            super.buyTicket(ticket);
            return;
        }

        var ticketPrice = ticket.calculatePrice(currentDiscount);
        validateCanBuy(ticketPrice);
        changeBalanceAndAddTicket(ticket, ticketPrice);
    }

    void setCurrentDiscount(Float currentDiscount) {this.currentDiscount = currentDiscount;}

    String firstName() {return firstName;}

    String lastName() {return lastName;}

    Float currentDiscount() {return currentDiscount;}
}
