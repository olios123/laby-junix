package org.example;

public class Calculator {

    public static double add(double... numbers) {
        double sum = 0;
        for (double number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static double multiply(double... numbers) {
        double sum = numbers[0];
        for (int i = 1; i <= numbers.length - 1; i++) {
            sum *= numbers[i];
        }
        return sum;
    }

    public static int abs(int number) {
        if (number < 0) return number * -1;
        return number;
    }

    public static double pow(double number, int exponent) {
        if (exponent == 0) return 1;
        if (exponent == 1) return number;

        double sum = number;
        for (int i = 1; i <= exponent - 1; i++) {
            sum *= number;
        }
        return sum;
    }

    // Sqrt X.YY
    public static double sqrt(double number) {
        String sqrtStr = String.valueOf(Math.sqrt(number));
        String[] sqrtSplit = sqrtStr.split("\\.");

        if (sqrtSplit[1].equals("0")) return Double.parseDouble(String.valueOf(sqrtSplit[0]));

        else return Double.parseDouble(sqrtSplit[0] + "." + sqrtSplit[1].substring(0, 2));
    }

    public static int factorial(int number) {
        int factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        return factorial;
    }
}
