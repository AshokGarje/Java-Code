class A{
    public void show1(){
        System.out.println("In A class");
    }
}

class B extends A {
    public void show2(){
        System.out.println("In B class");
    }
}

public class upcastingAndDowncasting {
    public static void main(String[] args){
        A obj = new B();
        obj.show1();

        B obj1 = (B) obj;  //downcasting
        obj1.show2();


        
    }
}
