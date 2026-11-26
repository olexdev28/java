import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = 1;
        double start = -10 - 2.5 * N;
        double end = 5 + 1.2 * N;
        double step = 0.5 + N / 20.0;

        try {
            double a = scanner.nextDouble();
            double c = scanner.nextDouble();

            for (double x = start; x <= end; x += step) {
                double underRoot1 = Math.exp(x) - Math.pow(Math.cos(Math.pow(x, 2) * Math.pow(a, 5)), 4);
                double underRoot2 = Math.abs(a + x * Math.pow(c, 4));
                double denominator = Math.exp(Math.sqrt(underRoot2));

                if (underRoot1 < 0 || underRoot2 < 0 || denominator == 0) {
                    continue;
                }

                double numerator = Math.sqrt(underRoot1) + Math.pow(Math.atan(a - Math.pow(x, 5)), 4);
                double L = numerator / denominator;
                System.out.println("x = " + x + " -> L = " + L);
            }

            double x = start;
            while (x <= end) {
                double underRoot1 = Math.exp(x) - Math.pow(Math.cos(Math.pow(x, 2) * Math.pow(a, 5)), 4);
                double underRoot2 = Math.abs(a + x * Math.pow(c, 4));
                double denominator = Math.exp(Math.sqrt(underRoot2));

                if (underRoot1 < 0 || underRoot2 < 0 || denominator == 0) {
                    x += step;
                    continue;
                }

                double numerator = Math.sqrt(underRoot1) + Math.pow(Math.atan(a - Math.pow(x, 5)), 4);
                double L = numerator / denominator;
                System.out.println("x = " + x + " -> L = " + L);
                x += step;
            }
        } catch (InputMismatchException e) {
            System.out.println("Помилка: введено некоректне значення аргументу.");
        }
    }
}