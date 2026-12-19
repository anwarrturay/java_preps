package collections;
import java.util.HashSet;

public class HashSetCollection {
    public static void main(String[] args) {
        // Is a collection that stores a unique values.
        // HashSet<Integer> studentIds = new HashSet<>();
        // HashSet<String> uuid = new HashSet<>();

        // uuid.add("udbtywyuawvdasvyeauiwegywegywenasbvhsa");
        // uuid.add("qwiewfyvxhbofehsrtswqttqwwiueo7639023");
        // uuid.add("qwiewfyvxhbofehsrtswqttqwwiueo7639023");

        // studentIds.add(101);
        // studentIds.add(102);
        // studentIds.add(8018);
        // studentIds.add(8028);
        // studentIds.add(101);

        // studentIds.remove(101);
        // studentIds.clear();

        // System.out.println(studentIds);
        // System.out.println(studentIds.isEmpty());

        // HASHSET DOES NOT GUARANTEE INSERTION ORDER.
        // HashSet<String> names = new HashSet<>();

        // names.add("John");

        // names.add("Mary");
        // names.add("David");
        // names.add("Saccohson");

        // System.out.println(names); // output [john, David,Saccohson, Mary]

        // TREESET - if you want your set to be in a sorted format
        // LINKED SET - if you want your set to be in an ordered format.

        // ASSIGNMENT 2
        HashSet<Integer> registrationNumbers = new HashSet<>();
        registrationNumbers.add(101);
        registrationNumbers.add(102);
        registrationNumbers.add(103);
        registrationNumbers.add(101);
        registrationNumbers.add(104);

        System.out.println(registrationNumbers);
        System.out.println(registrationNumbers.size());
        System.out.println(registrationNumbers.contains(102));
        registrationNumbers.remove(103);
    }
}
