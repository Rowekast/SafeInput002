import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int year = SafeInput.getRangedInt(input, "Enter your birth year: ", 1025, 2025);
        int month = SafeInput.getRangedInt(input, "Enter your birth month (1-12): ", 1, 12);

        int dayMax;
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                dayMax = 31;
                break;
            case 4: case 6: case 9: case 11:
                dayMax = 30;
                break;
            default:
                dayMax = 29;
        }

        int day = SafeInput.getRangedInt(input, "Enter your birth day (1-" + dayMax + "): ", 1, dayMax);
        int hour = SafeInput.getRangedInt(input, "Enter your birth hour (0-23): ", 0, 23);
        int minute = SafeInput.getRangedInt(input, "Enter your birth minute (0-59): ", 0, 59);

        System.out.printf("You were born on %04d-%02d-%02d at %02d:%02d%n", year, month, day, hour, minute);
    }
}
