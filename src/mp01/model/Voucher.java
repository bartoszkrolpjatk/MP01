package mp01.model;

import mp01.InvalidDataException;

import java.time.LocalDate;

public class Voucher {
    private final double value;
    private final LocalDate expirationDate;
    private boolean active;

    public Voucher(double value, LocalDate expirationDate) {
        if (value <= 0)
            throw new InvalidDataException("Voucher value must be positive", String.valueOf(value));
        if (expirationDate == null)
            throw new InvalidDataException("Expiration date cannot be null", "null");

        this.value = value;
        this.expirationDate = expirationDate;
        this.active = expirationDate.isAfter(LocalDate.now());
    }

    public boolean validToUse() {
        return active && expirationDate.isAfter(LocalDate.now());
    }

    public void setInactive() {
        active = false;
    }
    public double value() {return value;}
}
