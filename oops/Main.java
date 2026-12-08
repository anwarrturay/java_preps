package oops;
public class Main {
    public static void main(String[] args) {

        Person[] persons = {
            new Student("Anwar", "anwar@gmail.com"),
            new Lecturer("Aloysius", "aloysiusbampiakamara@gmail.com")
        };

        for(Person person : persons){
            String name = person.getName();
            String email = person.getEmail();
            System.out.println(name);
            System.out.println(email);
            person.displayRole();
        }

        // the type of the newly created object is PaymentMethod.
        // PaymentMethod payment = new BankTransfer();
        
        
        // payment = new MobileMoney();
        // payment = new CreditCard();
        
        // payment.pay(34.60);
        // payment.pay(294.67);
        // payment.pay(134.56);
    }
}

