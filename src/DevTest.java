import java.util.Scanner;

public class DevTest {
    public static void main() {
        Scanner in = new Scanner(System.in);
        String name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name);

        name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name);
    }

    /**
     * Get a non-zero length string from the user
     * @param pipe the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @return a non-empty String
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {

            System.out.print(prompt);
            retString = pipe.nextLine();
            if (retString.isEmpty()) {
                System.out.println("You must enter at least one character.");
            }
        }while (retString.isEmpty()) ;
            return retString;
    }
}
