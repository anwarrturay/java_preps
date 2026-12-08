package oops;
// Abstraction is the aspect of hiding key implementation details and only exposing the essential details necessary.
abstract class Animal {
    abstract void makeSound(); // abstract method without no implementation.

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

interface PaymentMethod{
    void pay(double amount);
}