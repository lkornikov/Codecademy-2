/** A simple calculator that can add numbers,
 subtract numbers, multiply numbers and divide numbers.*/
public class Calculator {
    public Calculator() {

    }
    public int add(int a, int b) {
        return a + b;
    }
    public int subtract(int a, int b) {
        return a - b;
    }
    public int multiply(int a, int b) {
        return a * b;
    }
    public int divide(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }
    public double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return a / b;
    }
    public int modulo(int a, int b) {
        return a % b;
    }
    public static void main(String[] args) {
        Calculator myCalculator = new Calculator();
        System.out.println(myCalculator.add(5,7));
        System.out.println(myCalculator.subtract(45,11));
        System.out.println(myCalculator.divide(15,3));
        System.out.println(myCalculator.divide((double)15,(double)0));
        System.out.println(myCalculator.divide((double)15,(double)2));
    }

}