public class Type_Casting_03 {
    public static void main(String[] args) {

        // *Automatic Casting / Widening / Upcasting
        System.out.println("\nAutomatic Casting / Widening / Upcasting");
        float fvar = 10.5f;
        double dvar = fvar;
        System.out.println(fvar);
        System.out.println(dvar);
        // no data loss

        // *Manual Casting / Narrowing / Downcasting
        System.out.println("\nManual Casting / Narrowing / Downcasting");
        float fvar2 = 10.5f;
        long lvar = (long) fvar2; // float to long
        System.out.println(fvar2);
        System.out.println(lvar);
        // data loss

        // *Advanced Type Casting
        // Primitive -> Non-Primitive
        System.out.println("\nAdvanced Type Casting");
        int var = 100;
        String str = String.valueOf(var); // int to String
        System.out.println(var + var);
        System.out.println(str + str);
        
        // Non-Primitive -> Primitive
        // Wrapper classes are used for this conversion
        String str2 = "200";
        int var2 = Integer.parseInt(str2); // String to int
        float var3 = Float.parseFloat(str2); // String to float
        System.out.println(str2 + str2);
        System.out.println(var2 + var2);
        System.out.println(var3 + var3);
    }
}

// Downcasting: Converting a larger data type to a smaller data type (data loss)
// double -> float -> long -> int -> char -> short -> byte

// Upcasting: Converting a smaller data type to a larger data type (no data
// loss)
// byte -> short -> char -> int -> long -> float -> double

// Advanced Type Casting
// Non-Primitive -> Primitive
// Non-Primitive -> Non-Primitive
// int, float, long, double -> String
// String -> int, float, long, double
// JSON Parsing
