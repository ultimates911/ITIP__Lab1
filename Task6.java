package com.ult1mma;

import java.util.Scanner;

public class Task6 {
    public static String checkAge(int age) {
        if (age >= 18) {
            return "совершеннолетний";
        } else {
            return "несовершеннолетний";
        }
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            int age = sc.nextInt();

            String result = checkAge(age);
            System.out.println(result);
        }
    }
}
