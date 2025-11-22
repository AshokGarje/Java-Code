class Add{
    public final void show(){
        System.out.println("By Ashok");
    }

    public void add(int a, int b){
        System.out.println(a+b);
    }
}

class Add1 extends Add{
    // public void show(){ // not work 
    //     System.out.println("By xyz");
    // }

}
public class finalKeyword {
    public static void main(String[] args){
        /*
         * final - variable, method, class
         * 
         * variable - make variable unchangable
         * class - stop the inheritance, no one can extended 
         * method - stop method overriding
         */

        Add1 obj = new Add1();
        obj.show();
        obj.add(5,7);        
    }
}
