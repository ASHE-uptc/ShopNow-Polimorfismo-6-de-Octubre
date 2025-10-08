package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.Product;

public class Order {

    private int ord_id;
    private List<Product> products=new ArrayList<>();
    private LocalDateTime ord_date;
    private PaymentMethod ord_paymethod;

    public Order(int ord_id, List<Product> products, LocalDateTime ord_date, PaymentMethod ord_paymethod) {
        this.ord_id = ord_id;
        this.products = products;
        this.ord_date = ord_date;
        this.ord_paymethod = ord_paymethod;
    }

    public int getOrd_id() {
        return ord_id;
    }

    public void setOrd_id(int ord_id) {
        this.ord_id = ord_id;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public LocalDateTime getOrd_date() {
        return ord_date;
    }

    public void setOrd_date(LocalDateTime ord_date) {
        this.ord_date = ord_date;
    }

    public PaymentMethod getOrd_paymethod() {
        return ord_paymethod;
    }

    public void setOrd_paymethod(PaymentMethod ord_paymethod) {
        this.ord_paymethod = ord_paymethod;
    }

    public void processOrder(){
        System.out.println("Proccessing Order..."); 
        System.out.println("\nShopNow Order /*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*");
        System.out.println("Order ID: "+ord_id+"--------------------------------------------");
        System.out.println("Order Date: "+LocalDateTime.now()+"\n");

        int counter=1;

        for(Product p: products){
            System.out.println("Product N."+counter+": ");
            counter++;
            System.out.println("Name: "+p.getPro_name());
            System.out.println("Product ID: "+p.getPro_id());
            System.out.println("Price: "+p.getPro_price());
            System.out.println("\n");
        }

        System.out.println("Payment Method: "+ord_paymethod);

        System.out.println("Total Cost: $"+totalCost());

        System.out.println("/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*");

    }

    @Override
    public String toString() {
        return "//////////////////////////////////////////////////////////////////\n"+
        "Order N." + ord_id +products+ "\nDate: " + ord_date + "\nPay Method: "+ord_paymethod+"\nTotal Cost: "+"\n//////////////////////////////////////////////////////////////////"+totalCost()+"\n";
                
    }

    double total;
    public double totalCost(){
        for (Product p : products) {
            total+=p.getPro_price();
        }
        return total;
    }





}
