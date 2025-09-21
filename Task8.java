package com.ult1mma;

import java.util.Scanner;

public class Task8 {
    public static boolean isPalindrome(String str) {
        String cleanedStr = str.replaceAll("\\s+", "").toLowerCase();

        String reversedStr = new StringBuilder(cleanedStr).reverse().toString();

        return cleanedStr.equals(reversedStr);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String input = sc.nextLine();

            boolean result = isPalindrome(input);
            System.out.println(result);
        }
    }
}
