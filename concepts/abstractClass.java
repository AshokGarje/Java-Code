abstract class Car{                 //abstract class
    public abstract void drive();

    public static void playMusic(){
        System.out.println("Play music");
    }
}

class WagonR extends Car{           //concrete class
    public void drive(){
        System.out.println("Driving...");
    }
    public static void color(){
        System.out.println("red Color");
    }
}
public class abstractClass {
    public static void main(String[] argd){
        /*
         *  A class declared with the keyword abstract.

            It cannot be instantiated (i.e., you can’t create objects from it).

            Can contain abstract methods (methods without a body) and non-abstract methods (with a body).

            Used to define a base class with partial implementation — meant to be inherited by subclasses.
         */
        
         //WagonR obj = new WagonR();
         //obj.drive();
         //obj.playMusic();

         

         Car.playMusic();
         
    }
}
