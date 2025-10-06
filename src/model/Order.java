package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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

    public LocalDateTime getOrd_date() {
        return ord_date;
    }

    public void setOrd_date(LocalDateTime ord_date) {
        this.ord_date = ord_date;
    }


    public Order(int ord_id,LocalDateTime ord_date){
        this.ord_id=ord_id;
        this.ord_date=ord_date;
    }

    public int getOrd_id() {
        return ord_id;
    }

    public void setOrd_id(int ord_id){
        this.ord_id = ord_id;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List getProducts(){
        return products;
    }

    public void AddProduct(Product newProduct){
        products.add(newProduct);
    }

    


    public double TotalCost(){
        double totalCost=0; //valor 0,00 por default


        for(int i=0;i<products.size();i++){
            totalCost+= products.get(i).getPro_price();
        }
        return totalCost;
    }

    public void ShowOrder(){
        System.out.println("\nShopNow Order /*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*/*");
        System.out.println("Order ID: "+ord_id+"--------------------------------------------");
        System.out.println("Order Date: "+LocalDateTime.now()+"\n");

        int counter=1;

        for(Product p: products){
            System.out.println("Product N."+counter+": ");
            System.out.println("Name: "+p.getPro_name());
            System.out.println("Product ID: "+p.getPro_id());
            System.out.println("Price: "+p.getPro_price());
            System.out.println("\n");
        }
    }

    public PaymentMethod getOrd_paymethod() {
        return ord_paymethod;
    }

    public void setOrd_paymethod(PaymentMethod ord_paymethod) {
        this.ord_paymethod = ord_paymethod;
    }



    public void proccesOrder(){
        System.out.println("Procesando orden..."+"\n Método de pago: "+ord_paymethod);
    }
}
