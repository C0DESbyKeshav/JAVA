public class Strings_11 {
    public static void main(String[] args) {
        // String str1 = "Hello";
        // String str2 = "World";

        // // Concatenation
        // String str3 = str1 + " " + str2;
        // System.out.println("Concatenated String: " + str3);

        // // Length
        // System.out.println("Length of str3: " + str3.length());

        // // Character at index
        // System.out.println("Character at index 1: " + str3.charAt(1));

        // // Substring
        // System.out.println("Substring from index 0 to 5: " + str3.substring(0, 5));

        // // Replace
        // System.out.println("Replace 'World' with 'Java': " + str3.replace("World",
        // "Java"));

        // // To Upper Case
        // System.out.println("To Upper Case: " + str3.toUpperCase());

        // // To Lower Case
        // System.out.println("To Lower Case: " + str3.toLowerCase());

        // // Trim
        // String str4 = " Hello World ";
        // System.out.println("Trimmed String: '" + str4.trim() + "'");

        // // Split
        // String[] words = str3.split(" ");
        // System.out.println("Splitted words:");
        // for (String word : words) {
        // System.out.println(word);
        // }

        // *Strings in Java are immutable
        String str1 = "Hello";
        String str2 = "Hello"; // both point to same memory location
        String str3 = new String("Hello"); // new memory location
        System.out.println(str1 == str2); // true, same reference
        System.out.println(str1 == str3); // false, different reference
        System.out.println(str1.equals(str3)); // true, same content

        // *For mutability use StringBuilder or StringBuffer
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        System.out.println(sb.toString()); // Hello World
        sb.deleteCharAt(0);
        System.out.println(sb.toString()); // ello World
        sb.replace(0, 4, "H");
        System.out.println(sb.toString()); // H World
        sb.insert(5, ",");
        System.out.println(sb.toString()); // H Wor,ld
        sb.reverse();
        System.out.println(sb.toString()); // dl,roW H
        sb.delete(0, 3);
        System.out.println(sb.toString()); // roW H

        // Both StringBuffer and StringBuilder are mutable classes
        // Thread-Safety

        // StringBuffer → Thread-safe, because all its methods are synchronized.
        // Multiple threads can safely operate on the same StringBuffer instance without corrupting data.
        // StringBuilder → Not thread-safe, because its methods are not synchronized.
        // It’s faster than StringBuffer, but if multiple threads try to use it at once, data may get corrupted.
    }
}
