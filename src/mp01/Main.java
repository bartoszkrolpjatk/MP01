package mp01;

import mp01.model.ContactDetails;
import mp01.model.PersistentObject;
import mp01.model.TicketType;
import mp01.model.Voucher;
import mp01.model.client.Client;
import mp01.model.client.Employee;

import java.io.IOException;
import java.time.LocalDate;
import java.time.Month;
import java.util.Map;

class Main {
    public static void main(String[] args) {
        try {
            PersistentObject.readExtent();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Can not read extent!");
            throw new RuntimeException(e);
        }

        presentData();

        System.out.println("---Creating clients---");

        Client michael = (Client) PersistentObject.findById(2L).orElseGet(() -> {
            System.out.println("Loading michael from extent");
            return Client.create(ContactDetails.create("423543654", "michael.scott@dunder.mifflin.com"));
        });
        System.out.println("Michael -client- created");

        Client jim = (Client) PersistentObject.findById(4L).orElseGet(() -> {
            System.out.println("Loading jim from extent");
            return Client.create("987234726", "jim.halpert@dunder.mifflin.com");
        });
        System.out.println("Jim -client- created");

        Employee kevin = (Employee) PersistentObject.findById(6L).orElseGet(() -> {
            System.out.println("Loading kevin from extent");
            return Employee.create("Kevin", "Malone", "092012013", "kevin.malone@dunder.mifflin.com");
        });
        System.out.println("Kevin -employee- created");
        System.out.println();

        System.out.println("---Add funds to accounts---");
        michael.addFunds(50);
        System.out.println("added 100 to michael's account");
        jim.addFunds(new Voucher(200, LocalDate.of(2027, Month.APRIL, 1)));
        System.out.println("added 200 value Voucher to jim's account");
        kevin.addFunds(1.7);
        System.out.println("added 1.7 to kevin's account");
        System.out.println();

        System.out.println("---Purchase tickets---");
        try {
            System.out.println("Michael is trying to buy 150-worth ticket but he's got only 50!");
            michael.purchaseTicket(TicketType.MONTH_3);
        } catch (InvalidDataException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
        michael.purchaseTicket(TicketType.MONTH_1);
        System.out.println("Michael purchased 100-worth ticket");
        jim.purchaseTicket(TicketType.MONTH_3);
        System.out.println("Jim purchased 150-worth ticket");
        kevin.purchaseTicket(TicketType.MINUTE_20);
        System.out.println("Kevin purchased 3.4-worth ticket with 50% discount");
        try {
            System.out.println("Kevin is trying to buy next ticket, but he's balance is: " + kevin.balance());
            kevin.purchaseTicket(TicketType.MINUTE_20);
        } catch (InvalidDataException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }

        presentData();

        try {
            PersistentObject.writeExtent();
        } catch (IOException e) {
            System.err.println("Exception while writing to database file! All not saved data has been lost.");
            throw new RuntimeException(e);
        }
    }

    private static void presentData() {
        Map<Long, PersistentObject> extent = PersistentObject.getExtent();
        if (extent.isEmpty())
            return;

        System.out.println("\n*** PRESENTING DATA***");
        extent.forEach((key, value) -> System.out.printf("Id: %s. Fields: %s\n", key, value));
    }
}
