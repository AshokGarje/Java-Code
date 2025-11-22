import java.util.*;
public class takingInputFromUser {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int roll_number;
        String name;
        double marks;

        System.out.println("Enter roll Number: ");
        roll_number = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("Enetr Name: ");
        name = scanner.nextLine();

        System.out.println("Enter Marks: ");
        marks = scanner.nextDouble();

        System.out.println("Your Data: " + "\nName : " + name + "\nRoll Number : " + roll_number + "\nMarks : " + marks);
        scanner.close();
    }
}
