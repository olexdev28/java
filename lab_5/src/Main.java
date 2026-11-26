import math.ExpressionCalculator;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            double x = scanner.nextDouble();
            double a = scanner.nextDouble();
            double c = scanner.nextDouble();

            ExpressionCalculator calcDefault = new ExpressionCalculator();
            double result1 = calcDefault.calculate();
            System.out.println(result1);

            ExpressionCalculator calcCustom = new ExpressionCalculator(x, a, c);
            double result2 = calcCustom.calculate();
            System.out.println(result2);

            double result3 = ExpressionCalculator.calculateStatic(x, a, c);
            System.out.println(result3);
        } catch (InputMismatchException e) {
            System.out.println("Помилка: введено некоректне значення аргументу.");
        }
    }
}