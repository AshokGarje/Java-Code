class human{
    private String name;
    private int age;
    
    public human(){     //default constructor
        name = "Ashok";
        age = 22;
    }
   
    public human(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }
}

public class constructor {
    public static void main(String[] args){

        human obj = new human("Suraj", 17);
        System.out.println("Name: "+obj.getName()+", Age:"+obj.getAge());
    }
}
