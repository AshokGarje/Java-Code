class A{
    public void show(){
        System.out.println("In A show");
    }

}

class B extends A{
    public void show(){
        System.out.println("In B show");
    }
}

class C extends A{
    public void show(){
        System.out.println("In C show");
    }
}

public class polymorphism {
    public static void main(String[] argd){
        // A obj = new B();
        // obj.show(); //in B show

        A obj = new A();
        obj.show(); // in A show

        obj = new B();
        obj.show(); //in B show

        obj = new C();
        obj.show(); //in C show
    }

}
