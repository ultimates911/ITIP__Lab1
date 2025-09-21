package com.ult1mma;

import java.util.Scanner;

public class Task3 {
    public static int sumDigits(int number) {
        int sum = 0;
        number = Math.abs(number);
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int inputNumber = sc.nextInt();
            int result = sumDigits(inputNumber);
            System.out.println(result);
        }
    }
}
