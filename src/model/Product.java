package model;
public class Product {
     private String pro_name;
    private int pro_id;
    private double pro_price;

    public Product(int pro_id, String pro_name, double pro_price){
        this.pro_name=pro_name;
        this.pro_id=pro_id;
        this.pro_price=pro_price;
    }

    public String getPro_name(){
        return pro_name;
    }

    public int getPro_id(){
        return pro_id;
    }

    public double getPro_price(){
        return pro_price;
    }


    
    @Override
    public String toString() {
        return "\nID: " + pro_id + "\nProduct: " + pro_name + "\nPrice=" + pro_price+"\n[:::::::::::::::::::::::::::::::::::::::]";
    }

    public void pro_showInfo(){
        System.out.println("Product Information--------- "+"\nProduct name: "+pro_name+"\nID:"+pro_id+"\nPrice:"+pro_price);
    }
}
