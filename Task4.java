package com.ult1mma;

import java.util.Scanner;

public class Task4 {
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int number = sc.nextInt();

            boolean result = isEven(number);
            System.out.println(result);
        }
    }
}
