package constructors;

public class Laptop {
    String brand;
    int ram;
    double price;
    Laptop(){
        System.out.println("Default laptop created");
    }
    Laptop(String brand,int ram,double price){
        this.brand=brand;
        this.ram=ram;
        this.price=price;
    }
    void displayLaptop(){
        System.out.println("Brand:"+brand);
        System.out.println("RAM:"+ram);
        System.out.println("Price:"+price);
    }
}
