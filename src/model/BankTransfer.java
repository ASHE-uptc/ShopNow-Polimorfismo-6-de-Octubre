package model;

public class BankTransfer extends PaymentMethod {
    private double accountnumber;
    private String bank_name;

    public BankTransfer(String owner, double amount, double accountname, String bank_name) {
        super(owner, amount);
        this.accountnumber = accountname;
        this.bank_name = bank_name;
    }

    public double getAccountnumber() {
        return accountnumber;
    }

    public void setAccountnumber(double accountname) {
        this.accountnumber = accountname;
    }

    public String getBank_name() {
        return bank_name;
    }

    public void setBank_name(String bank_name) {
        this.bank_name = bank_name;
    }

    @Override
    public String toString() {
        return "BankTransfer [accountname=" + accountnumber + ", bank_name=" + bank_name + ", Account Owner= "+getOwner()+"]";
    }

    public void proccesPayment(){
        toString();
    }
    
    

    

}
