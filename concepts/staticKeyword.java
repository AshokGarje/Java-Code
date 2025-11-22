class Mobile{
    String brand;
    int price;
    static String name;

    public void show(){
        System.out.println("Brand: "+brand + ", Name: "+name + ", Price: "+price);
    }

    public static void show1(Mobile obj){
        System.out.println("Brand: "+obj.brand + ", Name: "+name + ", Price: "+obj.price);
    }

    /*
        You can use static varaibles in static method,
        but you can't use non-static variable in static method.
        but it can possible indirectly by passing the object.
    */
}   

public class staticKeyword {
    public static void main(String[] args){
        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1_00_000;

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.price = 1_20_000;

        Mobile.name = "Samrtphone";

        obj1.show();
        obj2.show();

        Mobile.show1(obj2);
    }
}
