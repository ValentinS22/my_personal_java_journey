package payment;

public class CardPayment extends Payment implements Refundable {

    private final int cardDigits;
    private boolean refunded = false;

    public CardPayment(int priceInPaisa, int cardDigits) {
        super(priceInPaisa);
        if(cardDigits < 1000 || cardDigits > 9999) {
            throw new IllegalArgumentException("Last four digits of the card are required.");
        }
        this.cardDigits = cardDigits;
    }

    @Override
    public String getMethod() {
        return "CARD";
    }

    @Override
    public boolean authorize() {
        return true;
    }


    @Override
    public boolean refund() {
        if(!this.getProcessed() || this.refunded) {
            return false;
        } else {
            this.refunded = true;
            return true;
        }
    }

    @Override
    public boolean refunded() {
        return this.refunded;
    }
}
