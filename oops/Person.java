package oops;
abstract class Person {
    private String name;
    private String email;

    Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    abstract void displayRole();
}

class Student extends Person {
    Student(String name, String email) {
        super(name, email);
    }

    public void displayRole() {
        System.out.println("Role is Student.");
    }
}

class Lecturer extends Person implements Payable {
    Lecturer(String name, String email){
        super(name, email);
    }

    public void displayRole() {
        System.out.println("Role is Lecturer.");
    }

    public void calculatePayment(double amount) {
        System.out.println("Lecturer is being paid: " + amount);
    }
}
