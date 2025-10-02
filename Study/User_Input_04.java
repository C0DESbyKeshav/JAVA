import java.util.Scanner;

public class User_Input_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your ROLL NO: ");
        int rollNo = sc.nextInt();
        System.out.println("Your ROLL NO is: " + rollNo);

        System.out.print("\nEnter your fees: ");
        float fees = sc.nextFloat();
        System.out.println("Your fees is: " + fees);

        System.out.print("\nEnter your first name: ");
        String name = sc.next(); // only takes single word
        System.out.println("Your NAME is: " + name);

        sc.nextLine(); // consume leftover newline from next()

        System.out.print("\nEnter your full name: ");
        String fullName = sc.nextLine();
        System.out.println("Your FULL NAME is: " + fullName);

        System.out.print("\nEnter your grade: ");
        char grade = sc.next().charAt(0);
        System.out.println("Your GRADE is: " + grade); // only takes first character
        sc.close();
    }
}
