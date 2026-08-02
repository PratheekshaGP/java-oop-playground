package methodoverriding;

public class Dog extends Animal {
    @Override
    void sound(){
        System.out.println("Dog sound");
    }
    void bark(){
        System.out.println("Barking");
    }
}
