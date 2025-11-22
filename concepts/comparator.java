import java.util.*;


public class comparator {
    public static void main(String[] args){

        Comparator<Integer> com = new Comparator<Integer>() {
            public int compare(Integer i, Integer j){
                if( i % 10 > i % j){
                    return 1;
                }
                else{
                    return -1;
                }
            }
        };

        Comparator<String> comp = new Comparator<String>() {
            public int compare(String a, String b) {
                if(a.length() > b.length()){
                    return 1;
                }
                else{
                    return -1;
                }
            }
        };
        List<Integer> nums = new ArrayList<>();
        nums.add(43);
        nums.add(31);
        nums.add(72);
        nums.add(29);

        Collections.sort(nums, com);
        System.out.println(nums);

        List<String> str = new ArrayList<>();
        str.add("Ashok");
        str.add("Santosh");
        str.add("Sai");
        str.add("Veer");
        str.add("Prathamesh");

        Collections.sort(str, comp);
        System.out.println(str);
    }
}
