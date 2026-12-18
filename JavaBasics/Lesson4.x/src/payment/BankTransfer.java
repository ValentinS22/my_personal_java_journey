package payment;

public class BankTransfer extends Payment{

    private final String reference;

    public BankTransfer(int priceInPaisa, String reference) {
        super(priceInPaisa);
        if(reference == null || reference.isBlank()) {
            throw new IllegalArgumentException("Reference is required.");
        }
        this.reference = reference;
    }

    @Override
    public String getMethod() {
        return "BANK";
    }

    @Override
    public boolean authorize() {
        return true;
    }

}
