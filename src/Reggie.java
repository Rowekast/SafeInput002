import java.util.Scanner;

public class Reggie {
    static void main() {
        Scanner in = new Scanner(System.in);
        String pattern = "^\\d{3}-\\d{2}-\\d{4}$";
        String ssn = SafeInput.getRegexString(in, "Enter your SSN (format: nnn-nn-nnnn): ", pattern);
        System.out.println("Your SSN is: " + ssn);
        String pattern2 = "^(M|m)\\d{5}$";
        String mNumber = SafeInput.getRegexString(in, "Enter your M number (format: Mnnnnn): ", pattern2);
        System.out.println("Your M number is: " + mNumber);
        String pattern3 = "^[OoSsVvQq]$";
        String menuChoice = SafeInput.getRegexString(in, "Enter your menuChoice (O, S, V, Q): ", pattern3);
        System.out.println("Your menu choice is: " + menuChoice);
    }
}
