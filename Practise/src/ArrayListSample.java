import java.util.Collection;
import java.util.Iterator;
import java.util.TreeSet;

public class ArrayListSample {
    public static void main(String[] args) {
        Collection<Integer> nums = new TreeSet<>();
        //List<Integer> nums = new java.util.ArrayList();
        nums.add(8);
        nums.add(6);
        nums.add(70);
        nums.add(10);
        nums.add(8);
        nums.add(6);
        nums.add(70);
        nums.add(10);
        //  System.out.println(nums.indexOf(5));
        // nums.add("A");
        Iterator values = nums.iterator();
        while (values.hasNext())
            System.out.println(values.next());
//        for (Object n : nums) {
//            int num = (Integer)n;
//        }
     System.out.print(nums);
    }

}
