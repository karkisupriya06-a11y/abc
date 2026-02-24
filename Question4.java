
/**
 * Write a description of class Question4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Convert to uppercase
        System.out.println("Uppercase: " + text.toUpperCase());

        // Convert to lowercase
        System.out.println("Lowercase: " + text.toLowerCase());

        // Convert to Title Case
        String[] words = text.split(" ");
        String titleCase = "";

        for (String w : words) {
            if (w.length() > 0) {
                titleCase = titleCase + 
                            w.substring(0, 1).toUpperCase() + 
                            w.substring(1).toLowerCase() + " ";
            }
        }

        System.out.println("Title Case: " + titleCase.trim());
    }
}