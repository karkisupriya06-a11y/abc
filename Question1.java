
/**
 * Write a description of class question1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        // Concatenate the two strings
        String combined = s1.concat(s2);

        System.out.print("Enter third string to compare: ");
        String s3 = sc.nextLine();

        System.out.println("Combined string: " + combined);

        // Compare combined string with third string
        if (combined.equals(s3)) {
            System.out.println("The strings are equal.");
        } else {
            System.out.println("The strings are NOT equal.");
        }
    }
}