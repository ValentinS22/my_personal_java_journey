package payment;

public abstract class Payment {

    private int priceInPaisa;
    private boolean processed;

    public Payment(int priceInPaisa) {
        if(priceInPaisa <= 0) {
            throw new IllegalArgumentException("Amount must be postiive.");
        }
        this.priceInPaisa = priceInPaisa;
        this.processed = false;
    }

    public boolean getProcessed() {
        return processed;
    }

    public abstract String getMethod();

    public abstract boolean authorize();

    public final String process() {
        if(!processed) {
            this.processed = true;

            return getMethod() + " " + this.priceInPaisa + " Paisa: " + authorize();
        } else {
            return getMethod() + " already processed.";
        }
    }

}
