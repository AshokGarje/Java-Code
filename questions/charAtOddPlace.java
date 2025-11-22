import java.util.*;
public class charAtOddPlace {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        //List<Integer> list = new ArrayList<>();

        for(int i = 0; i< s.length();i++){
            if(i%2 == 1){
                System.out.print(s.charAt(i));
            }
        }
        sc.close();
    }
}
