package model;

public class PaymentMethod {
    private String owner;
    private double amount;

    public PaymentMethod(String owner, double amount) {
        this.owner = owner;
        this.amount = amount;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "PaymentMethod [owner=" + owner + ", amount=" + amount + "]";
    }

    public void proccesPayment(){
        toString();
    }
    

}
