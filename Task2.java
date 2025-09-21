package com.ult1mma;

import java.util.Scanner;

public class Task2 {
    public static double calculateArea(double length, double width) {
        return length * width;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            double length = sc.nextDouble();

            double width = sc.nextDouble();

            double area = calculateArea(length, width);

            if (area == (int) area) {
                System.out.println((int) area);
            } else {
                System.out.println(area);
            }
        }
    }
}
