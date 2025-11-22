class Human{
    private String name;
    private int age;

    void setName(String name){
        this.name = name;
    }

    String getName(){
        return name;
    }

    void setAge(int age){
        this.age = age;
    }

    int getAge(){
        return age;
    }
}

public class encapsulation {
    public static void main(String[] args){

        Human obj = new Human();
        obj.setName("Ashok");
        String name = obj.getName();

        obj.setAge(22);
        int age = obj.getAge();

        System.out.println("Name: "+name + ", Age: "+age);

    }
}
