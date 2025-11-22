public class dataTypes {
    public static void main(String[] args){

        /*
            java follows UNICODE not ASCII code
         * Data Types 
         * 1] Primitive
         * 
         * i) integer --> byte(1 bytes), short(2 bytes),
         *                int(4 bytes), long(8 bytes)
         * ii) float -->  float(4 bytes), double(8 bytes)(default)
         * iii) character -->  char(2 bytes)
         * iv) boolean -->  true or false
         */

         int num1 = 9;
         byte by = 127; //last value with byte
         short sh = 558;
         long l = 5847;

         float f = 5.8f;
         double d = 5.8;

         char c = 'k';

         boolean b = true;

         //literals

         int num2 = 0b101; //binary representation (0b prefix for binary)
         int num3 = 0x7E; //hexadecimal representation(0x prefix for hexadecimal)

         double num4 = 12e8; //12 * 10^12
         
         char ch = 'b';
         ch++; // work as a integer 

         System.out.println(ch);
    }
}
