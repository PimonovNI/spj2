package org.example;

public class Task2 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i <= 999; i++) {
            for (int j = 1; j <= 999; j++) {
                int s1 = i % 10 + i / 10 % 10 + i / 100;
                int s2 = j % 10 + j / 10 % 10 + j / 100;
                if (s1 == s2) {
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
