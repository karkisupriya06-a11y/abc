
/**
 * Write a description of class Question5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take initial string
        System.out.print("Enter first string: ");
        String first = sc.nextLine();

        // Take second string
        System.out.print("Enter second string: ");
        String second = sc.nextLine();

        // Create StringBuilder and append
        StringBuilder sb = new StringBuilder(first);
        sb.append(second);     // append second string
        sb.append(100);        // append integer
        sb.append("!");        // append special character

        // Print final string
        System.out.println("Final modified string: " + sb.toString());
    }
}