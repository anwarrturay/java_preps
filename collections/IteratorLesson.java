package collections;
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorLesson {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("John");
        names.add("Mary");
        names.add("David");
        names.add("James");
        names.add("Sarah");

        // iterator() creates the iterator for the collection
        Iterator<String> iterator = names.iterator();

        // hasNext checks if there's more elements to that ArrayList created
        while (iterator.hasNext()) {

            // calls the next element in the list and advance the iterator
            String student = iterator.next();

            if(student.contains("a")){
                System.out.println("Yes");
                iterator.remove();
            }

            System.out.println(student);
        }
    }
}
