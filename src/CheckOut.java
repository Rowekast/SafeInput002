import java.util.Scanner;

public class CheckOut {
    static void main() {
        Scanner in = new Scanner(System.in);
        double item = 0.0;
        double total = 0.0;
        do {
            item = SafeInput.getRangedDouble(in, "Enter price of your item, 0.50 to 10.00: ", 0.50, 10.00);
            total += item;
        } while (SafeInput.getYNConfirm(in, "Do you have another item to enter?"));
        System.out.printf("Subtotal: $%.2f%n", total);
    }
}