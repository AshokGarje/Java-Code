public class exceptionHandling {
    public static void main(String[] args){
        int i = 9;
        int j = 0;
        int arr[] = new int[5];
        String str = "";

        try{
            j = 18/i;
            System.out.println(arr[3]);
            System.out.println(str.charAt(2));
        }
        catch(ArithmeticException e){
            System.out.println(e);
        }

        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
        }

        catch(Exception e){
            System.out.println(e);
        }
        System.out.println(j);
        System.out.println("Bye");
    }
}
