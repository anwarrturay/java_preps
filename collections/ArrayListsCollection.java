package collections;
import java.util.ArrayList;

public class ArrayListsCollection {
    public static void main(String[] args) {
        // The Java Collections Framework is a set of interfaces and classes that help
        // you store, organize, retrieve and manipulate groups of objects.
        // ArrayList<String> students = new ArrayList<>();

        // students.add("John");
        // students.add("Mary");
        // students.add("David");
        // students.add("David");
        // students.add("Kosheka");

        // System.out.println("ORIGINAL LISTS: "+students);
        // // System.out.println("GET STUDENT AT INDEX 2: "+students.get(2));
        // students.set(1, "Sadat");
        // System.out.println("UPDATE INDEX AT 1: "+students);

        // // REMOVE AN ELEMENT - specify the index of the element you want to remove.
        // students.remove(2);
        // System.out.println("AFTER DELETION: "+students);

        // // THE LENGTH
        // System.out.println("SIZE OF THE LISTS: "+students.size());

        // // CHECKS IF AN ELEMENT EXISTS.
        // System.out.println("IS TRUE OR FALSE: "+students.contains("Kosheka"));

        // for (String student : students) {
        // System.out.println("EACH STUDENT NAME: "+student);
        // }

        // // CLEAR EVERYTHING IN THE LISTS
        // students.clear();
        // System.out.println("CLEARS EVERYTHING: "+students);

        // ASSIGNMENT 1
        ArrayList<String> students = new ArrayList<>();

        students.add("John");
        students.add("Mary");
        students.add("David");
        students.add("Sadat");
        students.add("Kosheka");

        for (String student : students) {
            System.out.println(student);
        }
        // updates one student
        students.set(0, "Bibi");

        // removes one student's name
        students.remove(2);
        System.out.println(students);
        System.out.println("TOTAL NUMBER OF STUDENTS: "+students.size());

    }
}
