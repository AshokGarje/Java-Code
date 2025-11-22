import java.util.*;
public class largeSmallNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        int[] numbers = new int[n];
        for(int i = 0; i<n;i++){
            numbers[i] = sc.nextInt();
            sc.nextLine();
        }

        int small = smallest(numbers);
        int large = largest(numbers);

        System.out.println(small + "," + large);

        sc.close(); 

    }

    public static int smallest(int[] arr){
        int small = arr[0];
        for(int num : arr) {
            if(num < small) {
                small = num;
            }
        }
        return small;
    }

    public static int largest(int[] arr){
        int large = arr[0];
        for(int num : arr) {
            if(num > large) {
                large = num;
            }
        }
        return large;
    }
}
