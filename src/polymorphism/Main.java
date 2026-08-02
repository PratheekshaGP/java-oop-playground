package polymorphism;

public class Main {
    public static void main(String[] args){
        Animal a=new Dog();
        Animal b=new Cat();
        a.sound();
        b.sound();
    }
}
