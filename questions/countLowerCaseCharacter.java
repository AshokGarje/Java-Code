import java.util.Scanner;
public class countLowerCaseCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String: ");
        String s = sc.nextLine();

        int lcount = 0;

        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch >= 'a' && ch <= 'z') {
                lcount++;
            }
        }

        if (lcount > 0) {
            System.out.println(lcount);            
        }
        else {
            System.out.println("Character not found");
        }
        sc.close();
    }
}
