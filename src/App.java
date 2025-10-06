import java.time.LocalDate;
import java.util.Scanner;
import model.*;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner ent=new Scanner(System.in);

        CreditCard card=new CreditCard("Axel", 1212124, (short) 2765, 67541452, LocalDate.now().plusDays(365));
        Wallet wallet=new Wallet("Axel", 213123, 111999922);
        BankTransfer bankTransfer=new BankTransfer("Axel Rincón", 88999889, 2424234, "Bancolombia" );

        System.out.println("Select a Payment Method: 1) Bank Transfer. 2) Wallet 3) Card");
        int option=ent.nextInt();

        switch (option) {
            
            case 1:
            ent.nextLine();
                Order order=new Order(option, null, null, bankTransfer);
                order.setOrd_paymethod(bankTransfer);
                System.out.println("Enter the owner of the account:");
                String enter_owner=ent.nextLine();
                bankTransfer.setOwner(enter_owner);
                System.out.println("Enter the Account Number:");
                double enter_accountnumber=ent.nextInt(); ent.nextLine();
                bankTransfer.setAccountnumber(enter_accountnumber);
                System.out.println("Enter the name of the bank:");
                String enter_bank=ent.nextLine();
                bankTransfer.setBank_name(enter_bank);

                
                order.proccesOrder();

                break;

            case 2:
            ent.nextLine();
            Order order2=new Order(option, null, null, bankTransfer);
                order2.setOrd_paymethod(wallet);
                System.out.println("Enter the owner of the wallet: \n");
                String enter_owner2=ent.nextLine();
                bankTransfer.setOwner(enter_owner2);
                System.out.println("Enter the Wallet id: \n");
                double enter_walletid=ent.nextInt();
                bankTransfer.setAccountnumber(enter_walletid);

                order2.proccesOrder();
                
                break;

            case 3:
            ent.nextLine();
            Order order3=new Order(option, null, null, bankTransfer);
                order3.setOrd_paymethod(card);
                
                System.out.println("Enter the owner of the card: \n");
                String enter_owner3=ent.nextLine();
                bankTransfer.setOwner(enter_owner3);
                System.out.println("Enter the Card id: \n");
                double enter_cardid=ent.nextInt();
                order3.proccesOrder();
                break;
        
            default:
                break;
        }

        System.out.println("Order Expiration: "+LocalDate.now().plusDays(1));

    }
}