package inheritance;

class Car extends Vehicle{
    String model;
    Car(String brand, String model){
        super(brand);
        this.model=model;
    }
}
