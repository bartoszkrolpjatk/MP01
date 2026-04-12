package mp01;

import java.time.LocalDate;

class Voucher {
    private final double value;
    private final LocalDate expirationDate;
    private boolean active;

    public Voucher(double value, LocalDate expirationDate) {
        if (value <= 0)
            throw new InvalidDataException("Voucher value must be positive", String.valueOf(value));
        if (expirationDate == null)
            throw new InvalidDataException("Expriation date cannot be null", "null");

        this.value = value;
        this.expirationDate = expirationDate;
        this.active = expirationDate.isBefore(LocalDate.now());
    }

    boolean validToUse() {
        return active && expirationDate.isAfter(LocalDate.now());
    }

    void setInactive() {
        active = false;
    }
    double value() {return value;}
}
