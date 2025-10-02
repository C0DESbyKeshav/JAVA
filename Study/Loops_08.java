public class Loops_08 {
    public static void main(String[] args) {
        // for-each loop
        int arr[] = { 10, 20, 30, 40, 50 };
        for (int e : arr) {
            System.out.println(e);
        }

        // labelled loops (inside main method)
        outer: // label for outer loop
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == 2 && j == 2) {
                    System.out.println("Breaking outer loop at i=" + i + " j=" + j);
                    break outer; // exits both loops
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
        System.out.println("Program ends.");
    }
}

// Loops in Java
// 1. for loop
// 2. while loop
// 3. do-while loop
// 4. for-each loop (enhanced for loop)
// 5. Labelled loops, labelled break & continue
// labelled means naming a loop so that it can be referred to by that name

// * NOTE:
// All executable code must be inside a method, constructor, or block.
// Labels can only be applied to loops/statements inside a method.
