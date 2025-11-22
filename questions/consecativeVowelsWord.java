import java.util.Scanner;
public class consecativeVowelsWord {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();

        String[] s2 = s1.split(" ");
        int count = 0;
        for(String s : s2){
            for(int i = 1;i<s.length();i++){
                if(isVowel(s.charAt(i-1))==true && isVowel(s.charAt(i))==true)
                {
                    count++;
                    break;
                }
            }
        }
        System.out.println(count);
        sc.close();
    }

    public static boolean isVowel(char c)
    {
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
        {
            return true;
        }
        return false;
    }

}


