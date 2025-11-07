package org.example;

import java.util.Random;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        final double PROB_HEAD = 0.86;
        final int NUM_TRIALS = 100000;

        System.out.print("Скільки разів Петро буде кидати монетку в одній грі? ");
        int tosses = scanner.nextInt();

        int[] streaks = new int[tosses + 1];

        for (int i = 0; i < NUM_TRIALS; i++) {
            int currentStreak = 0;
            int maxStreak = 0;

            for (int j = 0; j < tosses; j++) {
                if (random.nextDouble() < PROB_HEAD) {
                    currentStreak++;
                    maxStreak = Math.max(maxStreak, currentStreak);
                } else {
                    currentStreak = 0;
                }
            }

            streaks[maxStreak]++;
        }

        int mostLikelyStreak = 0;
        int maxCount = 0;
        for (int i = 0; i < streaks.length; i++) {
            if (streaks[i] > maxCount) {
                maxCount = streaks[i];
                mostLikelyStreak = i;
            }
        }

        System.out.println("\nНайімовірніша кількість 'орлів' поспіль: " + mostLikelyStreak);

        double totalWin = 0.0;

        for (int i = 0; i < NUM_TRIALS; i++) {
            int currentStreak = 0;
            int maxStreak = 0;

            for (int j = 0; j < tosses; j++) {
                if (random.nextDouble() < PROB_HEAD) {
                    currentStreak++;
                    maxStreak = Math.max(maxStreak, currentStreak);
                } else {
                    currentStreak = 0;
                }
            }

            if (maxStreak == mostLikelyStreak)
                totalWin += 5;
            else
                totalWin -= 1;
        }

        double avgWin = totalWin / NUM_TRIALS;

        System.out.printf("Середній виграш Ані за одну гру: %.3f $\n", avgWin);
        if (avgWin > 0)
            System.out.println("Гра вигідна для Ані!");
        else
            System.out.println("Гра невигідна для Ані!");

        System.out.println("\nЧастота випадінь різних довжин послідовностей:");
        for (int i = 0; i < streaks.length; i++) {
            if (streaks[i] > 0)
                System.out.printf("%2d орлів поспіль: %.2f%%\n", i, (100.0 * streaks[i] / NUM_TRIALS));
        }
    }
}
