package methodoverriding;

public class Main {
    public static void main(String[] args){
        Animal a=new Dog();
        a.sound();
        Dog d=(Dog)a;
        d.sound();
        d.bark();
    }
}
