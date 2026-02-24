
/**
 * Write a description of class Question7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NepaliPhoneValidator {

    // Method to validate Nepali mobile number
    public static boolean isValidPhone(String phone) {
        // Regex explanation:
        // ^       → start of string
        // (98|97) → number must start with 98 or 97
        // \\d{8}  → followed by exactly 8 digits
        // $       → end of string
        String regex = "^(98|97)\\d{8}$";
        return phone.matches(regex);
    }

    public static void main(String[] args) {
        // Test examples
        System.out.println(isValidPhone("9841234567")); // true
        System.out.println(isValidPhone("1234567890")); // false
        System.out.println(isValidPhone("98412345"));   // false
        System.out.println(isValidPhone("98-412-345")); // false
    }
}