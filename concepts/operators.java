public class operators {
    public static void main(String[] args){

        //Arithmatics operators
        int num1 = 12;
        int num2 = 5;

        int result = num1 * num2;
        result = num1 / num2;
        result = num1 % num2; // store the remainder

        num1 += 2;
        num1 -= 2;
        num1 *= 2;
        num1 %= 5;

        num2++;
        num2--;
        
        num1 = 1;
        //System.out.println(num1++); // 1
        //System.out.println(++num1); // 2

        // Relational operators >, <, <=, >=, ==, !=
        int x = 5;
        int y = 6;
        boolean res = x < y;

        String s1 = "Ashok";
        String s2 = "Ashok";

        //System.out.println(s1 == s2);

        // Logical Operators &&, ||, !, ^
        //System.out.println(!(s1 == s2 && x <= y));
        System.out.println(x ^ y);

        

    }
}
