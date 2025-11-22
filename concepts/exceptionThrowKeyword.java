//creating own exception class
class OwnException extends Exception{
    public OwnException(String str){
        super(str);
    } 
}

public class exceptionThrowKeyword {
    public static void main(String[] args){
        int i = 20;
        int j = 0;

        try{
            j = 18/i;
            if(j == 0){
                throw new OwnException("j should grater than 0"); //passing message is optional
            }
        }
        catch(OwnException e){
            j =18/1;
            System.out.println("18 is the default output"+e);
        }
        System.out.println(j);
    }
}
