package com.ult1mma;

import java.util.Scanner;

public class Task9 {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)){
            int number = sc.nextInt();

            boolean result = isPrime(number);
            System.out.println(result);
        }
    }
}
