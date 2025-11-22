import java.util.Scanner;
public class stringStartWithVowels {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String");
        String s1 = sc.nextLine();

        int vcount = 0;
        String[] s2 = s1.split(" ");

        for(String s : s2){
            char f = s.charAt(0);
            if(f == 'A' || f == 'E'|| f == 'I'|| f == 'O'|| f == 'U'|| f == 'a'|| f == 'e'|| f == 'i'|| f == 'o' || f == 'u'){
                vcount += 1;
            }              
        }
        if(vcount > 0) {
                System.out.println(vcount);
            }
            else{
                System.out.println("String not found");
            }  
        sc.close();
    }
}
