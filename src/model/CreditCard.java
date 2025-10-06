package model;

import java.time.LocalDate;

public class CreditCard extends PaymentMethod{
    private short card_cvv;
    private double card_number;
    private LocalDate card_expirationDate;

    public CreditCard(String owner, double amount, short card_cvv, double card_number, LocalDate card_expirationDate) {
        super(owner, amount);
        this.card_cvv = card_cvv;
        this.card_number = card_number;
        this.card_expirationDate = card_expirationDate;
    }

    public short getCard_cvv() {
        return card_cvv;
    }

    public void setCard_cvv(short card_cvv) {
        this.card_cvv = card_cvv;
    }

    public double getCard_number() {
        return card_number;
    }

    public void setCard_number(double card_number) {
        this.card_number = card_number;
    }

    public LocalDate getCard_expirationDate() {
        return card_expirationDate;
    }

    public void setCard_expirationDate(LocalDate card_expirationDate) {
        this.card_expirationDate = card_expirationDate;
    }

    @Override
    public String toString() {
        return "CreditCard [card_cvv=" + card_cvv + ", card_number=" + card_number + ", card_expirationDate="
                + card_expirationDate + ", Account Owner= "+getOwner()+"]";
    }

    public void proccesPayment(){
        toString();
    }
}
