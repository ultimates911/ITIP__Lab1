package com.ult1mma;

import java.util.Scanner;

public class Task5 {
    public static String daysToWeeks(int totalDays) {
        int weeks = totalDays / 7;
        int days = totalDays % 7;

        String weeksForm;
        if (weeks % 10 == 1 && weeks % 100 != 11) {
            weeksForm = "неделя";
        } else if (weeks % 10 >= 2 && weeks % 10 <= 4 && (weeks % 100 < 10 || weeks % 100 >= 20)) {
            weeksForm = "недели";
        } else {
            weeksForm = "недель";
        }

        String daysForm;
        if (days % 10 == 1) {
            daysForm = "день";
        } else if (days % 10 >= 2 && days % 10 <= 4) {
            daysForm = "дня";
        } else {
            daysForm = "дней";
        }

        return weeks + " " + weeksForm + " и " + days + " " + daysForm;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int days = sc.nextInt();

            String result = daysToWeeks(days);
            System.out.println(result);
        }
    }
}
