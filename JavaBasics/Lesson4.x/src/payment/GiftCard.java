package payment;

public class GiftCard implements Refundable{

    private boolean refunded = false;

    public GiftCard(double balance) {
        if(balance < 0.0D) {
            throw new IllegalArgumentException("Balance is required.");
        }
        this.balance = balance;
    }

    private double balance;

    @Override
    public boolean refunded() {
        return this.refunded;

    }

    @Override
    public boolean refund() {
        if(!this.refunded) {
            this.balance = 0.0D;
            this.refunded = true;
            return true;
        } else {
            return false;
        }
    }
}
