
/**
 * Write a description of class Question3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Get character at a given index
        System.out.print("Enter index: ");
        int index = sc.nextInt();
        System.out.println("Character at index " + index + " is: " + text.charAt(index));

        // Find first occurrence of a character
        System.out.print("Enter a character to find: ");
        char ch = sc.next().charAt(0);
        System.out.println("First occurrence index: " + text.indexOf(ch));

        sc.nextLine(); // clear buffer

        // Check if string contains a word
        System.out.print("Enter a word to search: ");
        String word = sc.nextLine();

        if (text.contains(word)) {
            System.out.println("Word found at index: " + text.indexOf(word));
        } else {
            System.out.println("Word not found.");
        }
    }
}