import java.util.*;

public class StringFunctions {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = "Trivandrum";
        String s2 = "  hello hi again  ";

        System.out.println("Enter the string: ");
        String s = sc.nextLine();

        System.out.println("Length of the entered string is: " + " " + s.length());
        System.out.println("Converted to Upper Case: " + " " + s.toUpperCase());
        System.out.println("Converted to Lower Case: " + " " +  s.toLowerCase());

        System.out.println("Concatenated 2 strings: " + " " + s.concat(" " + s1));
        System.out.println("Trimming the given string: " + " " + s2.trim());
        System.out.println("Substring extraction from index 3: " + " " + s.substring(3));
        System.out.println("Substring from index 5-10" + " " + s.substring(5, 10));
    
        
    }
    
}
