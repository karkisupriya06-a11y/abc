
/**
 * Write a description of class Question2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Remove leading and trailing spaces
        String trimmed = text.trim();
        System.out.println("After trim: " + trimmed);

        // Extract first 10 characters
        if (trimmed.length() >= 10) {
            String firstTen = trimmed.substring(0, 10);
            System.out.println("First 10 characters: " + firstTen);
        } else {
            System.out.println("String has less than 10 characters.");
        }

        // Split into words
        String[] words = trimmed.split(" ");

        System.out.println("Words in the string:");
        for (String w : words) {
            System.out.println(w);
        }
    }
}