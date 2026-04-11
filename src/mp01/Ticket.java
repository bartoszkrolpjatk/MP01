package mp01;

class Ticket {
    private static final float STUDENT_DISCOUNT = 0.5F;

    private final float basePrice;
    private Employee inspector;

    public Ticket(float basePrice) {
        this.basePrice = basePrice;
    }

    float calculatePrice() {
        return basePrice;
    }

    float calculatePrice(float discount) {
        if (discount > 1 || discount < 0)
            throw new InvalidDataException("Discount can't be negative and less than 1.", String.valueOf(discount));

        return basePrice * discount;
    }
}
