import java.util.Scanner;
public class findUpperCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String[] s2 = s1.split(" ");
        for(String s : s2){
            char ch = s.charAt(0);
            if(isUpperVowel(ch)) {
                System.out.println(s);
            }
        }
        sc.close();
    }
    
    public static boolean isUpperVowel(char ch) {
        if(ch == 'A' || ch == 'E' || ch == 'I' || ch =='O' || ch == 'U'){
            return true;
        }           
        return false;
    }
}
