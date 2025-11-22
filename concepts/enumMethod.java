enum Status{
    Running, Pending, Success, Failed;
}

enum Laptop{
    Macbook(2000), XPS(2200), Surface(1500), Thinkpad(1800);
    private int price;

    
    private Laptop() {
        price = 500;
    }

    private Laptop(int price) {
        this.price = price;
    }
    
    public void setPrice(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
    
}

public class enumMethod {
    public static void main(String[] args){
        // Status s = Status.Running;
         
        // System.out.println(s);

        // System.out.println(s.ordinal());

        // Status[] ss = Status.values();        
        // for(Status s : ss){
        //     System.out.println(s + " : " + s.ordinal());
        // }

        Status s = Status.Success;
        String str = switch(s){
            case Running -> "All good";
            case Pending -> "Please wait";
            case Success -> "Done";
            default ->"Try again";
        };    
        System.out.println(str);


        Laptop lap = Laptop.Macbook;
        System.out.println(lap + " : " + lap.getPrice());

        for(Laptop l : Laptop.values()){
            System.out.println(l + " : " + l.getPrice());
        }

    }
}
