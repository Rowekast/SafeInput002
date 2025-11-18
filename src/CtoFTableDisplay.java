public class CtoFTableDisplay {
    static void main() {

        System.out.printf("%7s  %12s%n", "Celsius", "Fahrenheit");
        for (int c = -100; c <= 100; c++) {
            double f = CtoF(c);
            System.out.printf("%7d  %12.1f%n", c, f);
        }
    }

    public static double CtoF(double Celsius) {
        return Celsius * 9.0 / 5.0 + 32.0;
    }
}
