package collections;
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorAssignment {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("John");
        names.add("Mary");
        names.add("David");
        names.add("James");
        names.add("Sarah");

        Iterator<String> iterator = names.iterator();

        while(iterator.hasNext()){
            String name = iterator.next();
            System.out.println("NAMES BEFORE CONDITION: "+name);
            if(name.toLowerCase().contains("a")){
                iterator.remove();
            }
            System.out.println("\n");
        }
        System.out.println("REMAINING NAMES AFTER CONDITION: "+names);
    }
}

// names.removeIf(n -> n.contains("a"));