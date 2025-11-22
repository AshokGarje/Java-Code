public class typeConversion {
    public static void main(String[] args){
        byte b = 127;
        int a = 12;

        b = (byte)a;  //casting

        double d = (double) a;

        char c = 'B';
        a = (int) c; // converting into ASCII value

        String ch = "123";
        a = Integer.parseInt(ch); 

        
        System.out.println(a);


    }
}
