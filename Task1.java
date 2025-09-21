package com.ult1mma;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            long celc = sc.nextLong();
            System.out.println(toFahrenheit(celc));
        }
    }

    public static long toFahrenheit(long celc) {
        return celc * 9 / 5 + 32;
    }
}
