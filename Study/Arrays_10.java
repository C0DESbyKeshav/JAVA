import java.util.Scanner;

public class Arrays_10 {
    public static void main(String[] args) {
        // 1D array
        int arr[] = {10, 20, 30, 40, 50};
        System.out.println(arr[0]); // 10
        System.out.println(arr[4]); // 50
        // System.out.println(arr[5]); // ArrayIndexOutOfBoundsException

        // 2D array
        int arr2D[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println(arr2D[0][0]); // 1
        System.out.println(arr2D[1][1]); // 5
        System.out.println(arr2D[2][2]); // 9

        // 3D array
        int arr3D[][][] = {
            {
                {1, 2}, {3, 4}
            },
            {
                {5, 6}, {7, 8}
            }
        };
        System.out.println(arr3D[0][0][0]); // 1
        System.out.println(arr3D[0][1][1]); // 4
        System.out.println(arr3D[1][1][1]); // 8

        // *Dynamic array
        // When the size of the array is not known at compile time
        // Scanner sc = new Scanner(System.in);
        // int size = sc.nextInt();
        // int dynArr[] = new int[size];
        // sc.close();

        // Jagged array (array of arrays with different lengths)
        int jaggedArr[][] = {
            {1, 2},
            {3, 4, 5},
            {6}
        };
        System.out.println(jaggedArr[0][1]); // 2
        System.out.println(jaggedArr[1][2]); // 5
        System.out.println(jaggedArr[2][0]); // 6

        // Special Array - character array
        char charArr[] = {'H', 'e', 'l', 'l', 'o'};
        System.out.println(charArr); // Hello (prints as string)
    }
}
