import java.text.SimpleDateFormat;
import java.util.Date;

public class Print_Variants_05 {
    public static void main(String[] args) {
        // Print Variants in Java
        System.out.println("Hello, World!"); // prints with a new line
        System.out.print("Hello, "); // prints without a new line
        System.out.print("World!"); // continues on the same line
        System.out.println(); // prints a new line
        System.out.printf("Hello, %s! You have %d new messages.%n", "Keshav", 5); // formatted print

        // To print the date and time
        System.out.println(new Date()); // prints current date and time
        // To format this date and time:
        // SimpleDateFormat ft = new SimpleDateFormat("E yyyy.MM.dd 'at' hh:mm:ss a zzz");
        SimpleDateFormat ft = new SimpleDateFormat("dd-mm-yyyy , hh:mm:ss a");
        String formattedDate = ft.format(new Date());
        System.out.println("Current Date and Time: " + formattedDate);
    }
}
