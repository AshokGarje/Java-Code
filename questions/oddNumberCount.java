import java.util.Scanner;
import java.util.*;
public class oddNumberCount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();
        int count = 0;

        List<Integer> number = new ArrayList<>();

        while( n != 0){
            int digit = n % 10;
            number.add(digit);
            
            n = n/10;
        }

        for(int i : number){
            if(i%2 == 1){
                count++;
            }
        }
        if(count >= 3){
            System.out.println("TRUE");
        }
        else{
            System.out.println("FALSE");
        }
        sc.close();
    }
}
