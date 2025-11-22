class E{
    public void show() throws ClassNotFoundException{
        Class.forName("exceptionThrowsKeyword");
    }
}

public class exceptionThrowsKeyword {
    static{
            System.out.println("Class loaded");    
        }
    public static void main(String[] args){
        E obj = new E();
        try{
            obj.show();
        }
        catch(ClassNotFoundException e){
            System.out.println(e);
        }
    }
}
