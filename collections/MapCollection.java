package collections;
import java.util.HashMap;
import java.util.Map;

public class MapCollection {
    public static void main(String[] args) {
        // HashMaps stores key-value pairs.
        // HashMap<Integer, String> students = new HashMap<>();

        // students.put(101, "John");
        // students.put(102, "Mary");
        // students.put(103, "David");

        
        // students.put(105, "Timber");
        // students.put(101, "Sadat");
        // students.remove(103);

        
        // System.out.println(students);
        // System.out.println(students.containsValue("Timber"));
        // System.out.println(students.keySet());
        // System.out.println(students.values());


        // Iterating through a hashMap.
        // for (Map.Entry<Integer, String> student : students.entrySet()) {

        //     System.out.println(
        //         student.getKey() + " : " + student.getValue()
        //     );

        // }

        // for(Map.Entry<Integer, String> student : students.entrySet()){
        //     System.out.println(student.getValue());
        //     System.out.println(student.getKey());
        // }

        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "John");
        students.put(102, "Mary");
        students.put(103, "David");
        students.put(104, "Joseph");
        students.put(105, "Turay");

        System.out.println(students.get(103));
        students.put(102, "Sadat");
        students.containsKey(105);

        for(Map.Entry<Integer, String> s : students.entrySet()){
            System.out.println(s.getKey() + " : "+ s.getValue());
        }
    }
}
