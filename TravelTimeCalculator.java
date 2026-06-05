import java.util.Scanner;

public class TravelTimeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice = "y";
        
        while (choice.equalsIgnoreCase("y")) {
            System.out.print("Enter miles: ");
            double miles = sc.nextDouble();
            System.out.print("Enter miles per hour: ");
            double mph = sc.nextDouble();
            sc.nextLine(); // consume newline
            
            double hours = miles / mph;
            int wholeHours = (int) hours;
            int minutes = (int) ((hours - wholeHours) * 60);
            
            System.out.println("Travel time is " + wholeHours + " hours and " + minutes + " minutes");
            System.out.println();
            
            System.out.print("Continue? (y/n): ");
            choice = sc.nextLine();
        }
        System.out.println("Bye!");
    }
}