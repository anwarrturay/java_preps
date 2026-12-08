package oops;
public class House {
    String roomColor;
    int numberOfRooms;
    String houseColor;

    // constructor which intializes the properties too a value.
    House(String roomColor, int numberOfRooms, String houseColor) {
        this.numberOfRooms = numberOfRooms;
        this.houseColor = houseColor;
        this.roomColor = roomColor;
    }

    void OpenHouse() {
        System.out.println("Opening house...");
    }

    public static void main(String[] args) {
        // User newUser = new User();
        // newUser.setName("sadat");
        // System.out.println(newUser.getName());

        // Car poscheCar = new Car();
        // poscheCar.brand = "Porsche";
        // poscheCar.numberOfDoors = 3;
        // System.out.println("Your  new car brand is: " + poscheCar.brand);

        // // POLYMORPYSM.
        // Payment bankpayment = new BankTransfer();
        // Payment mobilemoneypayment = new MobileMoney();

        // bankpayment.processPayment();
        // mobilemoneypayment.processPayment();

        // ABSTRACTION.
        Dog dog = new Dog();

        dog.makeSound();
        dog.sleep();
    }
}
