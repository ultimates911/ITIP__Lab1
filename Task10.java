package com.ult1mma;

import java.util.Scanner;

public class Task10 {
    public static void detectSeason(int seasonNum) {
        if (seasonNum == 12 || seasonNum <=2) {
            System.out.println("зима");
        }
        else if (seasonNum > 2 && seasonNum <=5) {
            System.out.println("весна");
        }
        else if (seasonNum > 5 && seasonNum <=8) {
            System.out.println("лето");
        }
        else if (seasonNum > 8 && seasonNum <=11) {
            System.out.println("осень");
        }
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int seasonNum = sc.nextInt();
            detectSeason(seasonNum);
        }
    }
}
