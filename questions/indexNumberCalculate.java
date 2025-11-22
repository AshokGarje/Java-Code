import java.util.Scanner;
public class indexNumberCalculate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char ch = sc.next().charAt(0);

        int index = checkIndex(s, ch);
        if(index > 0){
            System.out.println(index);
        }
        else {
            System.out.println("NA");
       }
        sc.close();
    }
    public static int checkIndex(String s, char ch){
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i) == ch) {
                return i;
            }
        }
        return 0;
    }
}

/* Find the index number of a character in a String
 * Input1 :
 --------------
  Carrot
  a
 
 * Output:
 ---------------
   1
*/