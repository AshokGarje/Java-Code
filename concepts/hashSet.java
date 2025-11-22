import java.util.*;
public class hashSet {
    public static void main(String[] args){
        Set<Integer> nums = new HashSet<>();
        nums.add(87);
        nums.add(95);
        nums.add(55);
        nums.add(63);
        nums.add(69);
        nums.add(95);


        Set<Integer> nums2 = new HashSet<>();
        nums2.add(88);
        nums2.add(55);
        nums2.add(59);
        nums2.add(63);
        nums2.add(68);
        nums2.add(91);

        //nums.addAll(nums2); 

        //nums.retainAll(nums2); //Intersection 

        nums.removeAll(nums2); //Differance

        Iterator<Integer> it = nums.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }


        //Treeset
        Set<String> set = new TreeSet<>();
        set.add("Ashok");
        set.add("Suraj");
        set.add("Santosh");
        set.add("Shriram");
        set.add("Satish"); // duplicate, will be ignored

        // for(String s : set){
        //     System.out.println(s);
        // }
        Iterator<String> itr = set.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
