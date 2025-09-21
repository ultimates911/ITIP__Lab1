package com.ult1mma;

import java.util.Scanner;

public class Task7 {
    public static double average(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double num1 = sc.nextDouble();

            double num2 = sc.nextDouble();

            double num3 = sc.nextDouble();

            double result = average(num1, num2, num3);

            if (result == (int) result) {
                System.out.println((int) result);
            } else {
                System.out.println(result);
            }
        }
    }
}
