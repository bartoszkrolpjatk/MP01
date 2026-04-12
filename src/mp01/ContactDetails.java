package mp01;

import java.util.regex.Pattern;

class ContactDetails extends PersistentObject {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^.+@.+$");

    private String phoneNumber;
    private String emailAddress;

    static ContactDetails create(String phoneNumber, String emailAddress) {
        if (phoneNumber == null || phoneNumber.length() != 9)
            throw new InvalidDataException("Invalid phone number format.", phoneNumber);
        if (emailAddress == null || !EMAIL_PATTERN.matcher(emailAddress).find())
            throw new InvalidDataException("Invalid email address format.", emailAddress);
        return new ContactDetails(phoneNumber, emailAddress);
    }

    private ContactDetails(String phoneNumber, String emailAddress) {
        super();
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    String phoneNumber() {return phoneNumber;}

    String emailAddress() {return emailAddress;}

    void setPhoneNumber(String phoneNumber) {this.phoneNumber = phoneNumber;}

    void setEmailAddress(String emailAddress) {this.emailAddress = emailAddress;}
}
