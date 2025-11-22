public class loop {
    public static void main(String[] args){
        //for loop
        /* 
        for(int i = 1; i<=5;i++){
            System.out.println("DAY " + i);
            for(int j = 9; j<=18;j++){
                System.out.println(j + " - " + (j+1));
            }
        }
        */

        // while loop
        /* *
        int i = 0;
        while(i < 20){
            System.out.println(i);
            i++;
        }
        */

        //do-while loop
        int i = 5;
        do{
            System.out.println(i);
            i--;
        }while(i < 0); // Executes only once 
        System.out.println();
    }
}
