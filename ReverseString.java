
/**
 * Write a description of class Question6A here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input from the user
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Call the method to reverse the string
        String reversed = reverseString(input);

        // Display the reversed string
        System.out.println("Reversed string: " + reversed);

        scanner.close();
    }

    // Method to reverse a string manually
    public static String reverseString(String str) {
        String result = "";
        // Loop from the end to the beginning of the string
        for (int i = str.length() - 1; i >= 0; i--) {
            result += str.charAt(i);  // Add each character to result
        }
        return result;
    }
}