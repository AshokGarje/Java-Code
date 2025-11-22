class Mobile{
    String brand;
    int price;
    static String name;

    public Mobile(){
        brand = "";
        price = 500;
        System.out.println("In constructor.");
    }
    static{ 
        name = "smartphone";
        System.out.println("In static block");
    }
}

public class staticBlocks {
    public static void main(String[] args){
        //Mobile obj1 = new Mobile();
        //Mobile obj2 = new Mobile();

        /*
            static block load exactly once 
            irrespective of how many object are created.

            class loads only once in a program.

            without creating object static block not initialize.
         */

        //way to initialize static block without creation object
        //Class.forName("Mobile");  
    }
    
}
