package oops;
public class Vehicle {
    String brand;
    String year;

    Vehicle(String brand, String year){
        this.brand = brand;
        this.year = year;
    }
    
    void start() {
        System.out.println("Vehicle started");
    }


}

class Car extends Vehicle{
    String color;

    Car(String brand, String year, String color){
        super(brand, year);
        this.color = color;
    }

}

class MotorCycle extends Vehicle{
    String sound;

    MotorCycle(String sound){
        this.sound = sound;
    }
}

Car car = new Car("Yellow");
car.brand = "Porsche";

MotorCycle motorcylcle = new MotorCycle("Vooooooom");
motorcylcle.year = "2026";

