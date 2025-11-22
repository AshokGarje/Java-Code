import java.util.*;
public class arrayList {
    public static void main(String[] str){
        ArrayList<Integer> nums = new ArrayList<>();

        nums.add(5);
        nums.add(8);
        nums.add(9);
        nums.add(1);
        nums.add(7);

        nums.set(1, 2); //update existing element
        
        int n = nums.getFirst(); //accessing first element

        int m = nums.get(3); //accessing number at index

        int size = nums.size();

        Collections.reverse(nums); //reverse the element

        Collections.sort(nums); //sorting element
        // nums.sort(Integer :: compareTo); //sorting element

        Collections.swap(nums, 0, 4);

        nums.remove(nums.size() - 1); //remove the element from last position

        boolean ans = nums.isEmpty(); //check list is empty or not

        boolean yn = nums.contains(5); //check element is present or not

        System.out.println(yn);
        for(Integer num : nums){
            System.out.println(num);
        }
        

    }
}   
