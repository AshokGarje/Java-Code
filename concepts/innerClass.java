class A{
    public void show(){
        System.out.println("In show");
    }

    static class B{
        public void config(){
            System.out.println("in config");
        }
    }
}

public class innerClass {
    public static void main(String[] args){

        //You cannot make outer class static
        A obj = new A(){
            public void show(){         //Anonymous Inner class
                System.out.println("In new Show");
            }
        };
        obj.show();

        //A.B obj1 = obj.new B(); // if class is not static
        //obj1.config();

        A.B obj1 = new A.B(); //only class is static
        obj1.config();
    }
}
