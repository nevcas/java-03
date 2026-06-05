import java.util.Scanner;
import java.text.NumberFormat;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice = "y";
        
        while (choice.equalsIgnoreCase("y")) {
            System.out.print("Enter degrees Fahrenheit: ");
            double fahrenheit = sc.nextDouble();
            sc.nextLine(); // consume newline
            
            double celsius = (fahrenheit - 32) * 5 / 9;
            
            NumberFormat nf = NumberFormat.getNumberInstance();
            nf.setMaximumFractionDigits(2);
            
            System.out.println("Degrees Celsius: " + nf.format(celsius));
            System.out.println();
            
            System.out.print("Continue? (y/n): ");
            choice = sc.nextLine();
        }
        System.out.println("Bye!");
    }
}