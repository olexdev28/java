package math;

public class ExpressionCalculator {
    private double x;
    private double a;
    private double c;

    public ExpressionCalculator() {
        this.x = 1.0;
        this.a = 2.0;
        this.c = 1.5;
    }

    public ExpressionCalculator(double x, double a, double c) {
        this.x = x;
        this.a = a;
        this.c = c;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getC() {
        return c;
    }

    public void setC(double c) {
        this.c = c;
    }

    public double calculate() {
        return calculateStatic(this.x, this.a, this.c);
    }

    public static double calculateStatic(double x, double a, double c) {
        double underRoot1 = Math.exp(x) - Math.pow(Math.cos(Math.pow(x, 2) * Math.pow(a, 5)), 4);
        double underRoot2 = Math.abs(a + x * Math.pow(c, 4));
        double denominator = Math.exp(Math.sqrt(underRoot2));

        if (underRoot1 < 0 || underRoot2 < 0 || denominator == 0) {
            return Double.NaN;
        }

        double numerator = Math.sqrt(underRoot1) + Math.pow(Math.atan(a - Math.pow(x, 5)), 4);
        return numerator / denominator;
    }
}