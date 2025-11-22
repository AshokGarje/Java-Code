import java.util.*;
public class hashMap {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Ashok", 99);
        map.put("Suraj", 100);
        map.put("Santosh", 99);
        map.put("Satish", 95);
        map.put("Shriram", 91);

        map.get("Suraj");

        map.keySet(); 

        map.values();

        map.put("Mauli", 96);

        map.remove("Mauli");

        
        for(String name : map.keySet()) {
            System.out.println(name + ": " + map.get(name));
        }

        Map<Integer, Integer> freq = new HashMap<>();

        int nums[] = {1,2,2,1,3,4,3};
        for(int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for(int num : freq.keySet()) {
            System.out.println(num + ": " + freq.get(num));
        }

    }
}
