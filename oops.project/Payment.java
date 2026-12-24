
public class Payment {
    private double amount;
    private String method;
    private boolean paid;

    public Payment() {
    }

    public Payment(double amount, String method) {
        this.amount = amount;
        this.method = method;
        this.paid = true;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}
