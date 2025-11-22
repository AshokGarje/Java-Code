interface A{
    /*
         * It's just like a class all methods by default public abstract
         * All the variables in interface are by default final and static.
         */
    int age = 22;
    String area = "Pune";

    void show();
    void config();

}
class B implements A{

    //if methods of A not define in B then B by default abstract class
    public void show(){
        System.out.println("In show()");
    }

    public void config(){
        System.out.println("In config())");
    }
}

public class interfaces {
    public static void main(String[] args){
        A obj;
        obj = new B();
        obj.show();

        System.out.println(A.area);


        
    }
}
