package model;

public class Wallet extends PaymentMethod{
    private int wallet_id;

    public Wallet(String owner, double amount, int wallet_id) {
        super(owner, amount);
        this.wallet_id = wallet_id;
    }

    public int getWallet_id() {
        return wallet_id;
    }

    public void setWallet_id(int wallet_id) {
        this.wallet_id = wallet_id;
    }

    @Override
    public String toString() {
        return "Wallet [wallet_id=" + wallet_id + ", Account Owner= "+getOwner()+"]";
    }

    public void proccesPayment(){
        toString();
    }

}
