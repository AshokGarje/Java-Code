public class ifElse {
    public static void main(String[] args){
        int x = 8;
        int y = 9;
        int z = 10;

        if (x > y && x > z) {
            System.out.println(x);
        }
        else if(y > z){
            System.out.println(y);
        }
        else{
            System.out.println(z);
        }

        //ternary operator
        int n = 4;
        String ans = n%2 == 0 ? "non prime" : "prime";
        System.out.println(ans);
    }
}
