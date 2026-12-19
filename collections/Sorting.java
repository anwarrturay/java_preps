package collections;
import java.util.ArrayList;
import java.util.Collections;

public class Sorting {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(45);
        nums.add(12);
        nums.add(89);
        nums.add(23);
        nums.add(67);
        nums.add(10);

        Collections.sort(nums);
        System.out.println("ASCENDING ORDER: "+nums);

        Collections.sort(nums, Collections.reverseOrder());
        System.out.println("DESCENDING ORDER: "+nums);

        
    }
}
