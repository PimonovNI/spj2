package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість дітей (n): ");
        int n = scanner.nextInt();

        System.out.print("Введіть кількість слів у лічилці (m): ");
        int m = scanner.nextInt();

        List<Integer> children = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            children.add(i);
        }

        int index = 0;

        while (children.size() > 1) {
            index = (index + m - 1) % children.size();

            System.out.println("Вибуває дитина № " + children.get(index));

            children.remove(index);
        }

        System.out.println("\nОстанньою залишилась дитина № " + children.get(0));
    }
}
