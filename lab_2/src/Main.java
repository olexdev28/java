import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double x = scanner.nextDouble();
        double a = 2.0;
        double c = 1.5;

        double underRoot1 = Math.exp(x) - Math.pow(Math.cos(Math.pow(x, 2) * Math.pow(a, 5)), 4);
        double underRoot2 = Math.abs(a + x * Math.pow(c, 4));
        double denominator = Math.exp(Math.sqrt(underRoot2));

        if (underRoot1 >= 0 && underRoot2 >= 0 && denominator != 0) {
            double numerator = Math.sqrt(underRoot1) + Math.pow(Math.atan(a - Math.pow(x, 5)), 4);
            double L = numerator / denominator;
            System.out.println(L);
        } else {
            System.out.println("Значення змінних не належать області допустимих значень виразу.");
        }
    }
}