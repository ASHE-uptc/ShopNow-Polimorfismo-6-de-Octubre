import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;
import model.*;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner ent=new Scanner(System.in);
        boolean exit=false;

        List<Product>productsList=ProductLoader.LoadProducts("src/catalog.txt");
        List<Order>orders=new ArrayList<>();
        List<Product> orderProducts = new ArrayList<>();
        Order main_order=new Order(0, orderProducts, LocalDateTime.now(), null );
    
        while (exit!=true) {
            System.out.println("This is the Main Menu of ShopNow----------------------------------");
            System.out.println("1) See Product List");
            System.out.println("2) New Order");
            System.out.println("3) See Orders");
            System.out.println("--------------------------------------------------------------------");

            short optn=ent.nextShort();

            switch (optn) {
                case 1: 
                System.out.println("Product List -----------------------------------------");
                    for (Product p: productsList) {
                        System.out.println(p);
                    }
                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                    System.out.println("Enter 0 to back");

                    short back=ent.nextShort();

                    if (back==0) {
                        break;
                    }
                    
                    break;

                case 2:
                    orderProducts = new ArrayList<>();
                    System.out.println("Enter the ID of the product:");
                    short id_selected = ent.nextShort();

                    Product product_selected = null;

                    for (Product p : productsList) {
                        if (p.getPro_id() == id_selected) {
                            product_selected = p;
                            break;
                        }
                    }
                
                    orderProducts.add(product_selected);
                    
                    System.out.println("You have added: " + product_selected.getPro_name() + "\n");
                
                    boolean adding = true;
                    while (adding) {
                        System.out.println("Press | 1) Add another product | 2) Continue to Pay |");
                        short ask_add = ent.nextShort();

                        switch (ask_add) {
                            case 1:
                                System.out.println("Enter the ID of the product:");
                                id_selected = ent.nextShort();
                                product_selected = null;
                        
                                for (Product p : productsList) {
                                    if (p.getPro_id() == id_selected) {
                                        product_selected = p;
                                        break;
                                    }
                                }
                            
                                orderProducts.add(product_selected);
                                System.out.println("You have added: " + product_selected.getPro_name() + "\n");
                                break;
                            
                            case 2:
                                adding = false;
                                break;
                            
                            default:
                                System.out.println("Select a valid option.");
                        }
                    }

                    // Selección de método de pago
                    PaymentMethod paymentMethod = null;
                    System.out.println("Select a Payment Method: \n1) Bank Transfer \n2) Wallet \n3) Card");
                    int option = ent.nextInt();

                    switch (option) {
                        case 1:
                            ent.nextLine();
                            BankTransfer bankTransfer = new BankTransfer(null, 0, 0, null);
                            System.out.println("Enter the owner of the account:");
                            bankTransfer.setOwner(ent.nextLine());
                            System.out.println("Enter the Account Number:");
                            bankTransfer.setAccountnumber(ent.nextInt()); ent.nextLine();
                            System.out.println("Enter the name of the bank:");
                            bankTransfer.setBank_name(ent.nextLine());
                            paymentMethod = bankTransfer;
                            break;
                    
                        case 2:
                            ent.nextLine();
                            Wallet wallet = new Wallet(null, 0, 0);
                            System.out.println("Enter the owner of the wallet:");
                            wallet.setOwner(ent.nextLine());
                            System.out.println("Enter the Wallet ID:");
                            wallet.setWallet_id(ent.nextInt());
                            paymentMethod = wallet;
                            break;
                    
                        case 3:
                            ent.nextLine();
                            CreditCard card = new CreditCard("null", 0, (short) 0, 0, LocalDate.now());
                            System.out.println("Enter the owner of the card:");
                            card.setOwner(ent.nextLine());
                            System.out.println("Enter the Card number:");
                            card.setCard_number(ent.nextInt());
                            paymentMethod = card;
                            break;
                    
                        default:
                            System.out.println("Invalid payment option.");
                            break;
                    }

                        // Crear la nueva orden 
                        Order newOrder = new Order(orders.size() + 1, orderProducts, LocalDateTime.now(), paymentMethod);
                        orders.add(newOrder);

                        newOrder.processOrder();

                        System.out.println("Enter 0 to back");
                        short back2 = ent.nextShort();
                        if (back2 == 0) {
                            break;
                        }
                    break;

                case 3:
                if (orderProducts!=null) { 
                    for (Order o : orders) { 
                    System.out.println(o); } 

                    System.out.println("+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+");
                    System.out.println("Enter 0 to back");

                    short back3=ent.nextShort();

                    if (back3==0) {
                        break;
                    }

                } else{ System.out.println("You must make one order at least."); 
                }
                break;
                
                default:
                System.out.println("Select a valid option.");
                    break;
            }
        }
        System.out.println("Order Expiration: "+LocalDate.now().plusDays(1));
    }
}