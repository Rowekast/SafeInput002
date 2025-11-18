import java.util.Scanner;

public class DevTest {
    public static void main() {
        Scanner in = new Scanner(System.in);
        String name = getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name);

        name = SafeInput.getNonZeroLenString(in, "Enter your name: ");
        System.out.println("Hello, " + name);

        int age = getInt(in, "Enter your age: ");
        System.out.println("You are " + age + " years old.");

        age = SafeInput.getInt(in, "Enter your age: ");
        System.out.println("You are " + age + " years old.");

        double salary = getDouble(in, "Enter your salary: ");
        System.out.println("Your salary is " + salary);

        salary = SafeInput.getDouble(in, "Enter your salary: ");
        System.out.println("Your salary is " + salary);

        int favNum = getRangedInt(in, "Enter your favNum: ", 1, 10);
        System.out.println("Your fav num is " + favNum);

        favNum = SafeInput.getRangedInt(in, "Enter your favNum: ", 1, 10);
        System.out.println("Your fav num is " + favNum);

        double price = getRangedDouble(in, "Enter the price: ", 1.00, 10.00);
        System.out.println("The price is " + price);

        price = SafeInput.getRangedDouble(in, "Enter the price: ", 1.00, 10.00);
        System.out.println("The price is " + price);

        boolean confirm = getYNConfirm(in, "Do you want to continue?");
        System.out.println("You selected: " + confirm);

        confirm = SafeInput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("You selected: " + confirm);

        String email = getRegexString(in, "Enter your email: ", "^[\\w.]+@[\\w.]+$");
        System.out.println("Your email is: " + email);

        email = SafeInput.getRegexString(in, "Enter your email: ", "^[\\w.]+@[\\w.]+$");
        System.out.println("Your email is: " + email);
    }

    /**
     * Get a non-zero length string from the user
     *
     * @param pipe   the Scanner instance to use for input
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
        } while (retString.isEmpty());
        return retString;
    }

    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @return the integer entered by the user
     */
    public static int getInt(Scanner pipe, String prompt) {
        int retInt = 0;
        boolean done = false;
        do {
            System.out.print(prompt);
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                done = true;
            } else {
                System.out.println("You must enter an integer.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retInt;
    }

    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @return the integer entered by the user
     */
    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble = 0;
        boolean done = false;
        do {
            System.out.print(prompt);
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                done = true;
            } else {
                System.out.println("You must enter an integer");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retDouble;
    }
    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @param low    the minimum acceptable integer (inclusive)
     * @param high   the maximum acceptable integer (inclusive)
     * @return the integer entered by the user between low and high
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt = 0;
        boolean done = false;
        do {
            System.out.print(prompt + " [ " + low + " - " + high + " ] : ");
            if (pipe.hasNextInt()) {
                retInt = pipe.nextInt();
                if (retInt >= low && retInt <= high) {
                    done = true;
                } else {
                    System.out.println("You must enter an integer between " + low + " and " + high);
                }
            } else {
                System.out.println("You must enter an integer.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retInt;
    }
    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @param low    the minimum acceptable double (inclusive)
     * @param high   the maximum acceptable double (inclusive)
     * @return the double entered by the user between low and high
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retDouble = 0;
        boolean done = false;
        do {
            System.out.print(prompt + " [ " + low + " - " + high + " ] : ");
            if (pipe.hasNextDouble()) {
                retDouble = pipe.nextDouble();
                if (retDouble >= low && retDouble <= high) {
                    done = true;
                } else {
                    System.out.println("You must enter an integer between " + low + " and " + high);
                }
            } else {
                System.out.println("You must enter an integer.");
            }
            pipe.nextLine(); // clear the buffer
        } while (!done);
        return retDouble;
    }
    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @return true if the user enters Y, false if the user enters N
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean retVal = false;
        boolean done = false;
        do {
            System.out.print(prompt + " [Y/N]: ");
            response = pipe.nextLine().toUpperCase();
            if (response.equals("Y")) {
                retVal = true;
                done = true;
            } else if (response.equals("N")) {
                retVal = false;
                done = true;
            } else {
                System.out.println("You must enter Y or N.");
            }
        } while (!done);
        return retVal;
    }
    /**
     * @param pipe   the Scanner instance to use for input
     * @param prompt the prompt to display to the user to indicate what to enter
     * @param regex  the regular expression the input must match
     * @return the string entered by the user that matches the regex
     */
    public static String getRegexString(Scanner pipe, String prompt, String regex) {
        String retString = "";
        boolean done = false;
        do {
            System.out.print(prompt + "[" + regex + "]: ");
            retString = pipe.nextLine();
            if (retString.matches(regex)) {
                done = true;
            } else {
                System.out.println("You must enter a string that matches the pattern: " + regex + " Please try again.");
            }
        } while (!done);
        return retString;
    }
}