package constructors;

public class Main {
    public static void main(String[] args){
        Laptop l1=new Laptop("Dell",12,30000);
        l1.displayLaptop();
        System.out.println();
        Laptop l2=new Laptop("Asus",16,70000);
        l2.displayLaptop();
    }
}
