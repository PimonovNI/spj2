package org.example;

import java.util.*;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість рядків: ");
        int rows = scanner.nextInt();

        System.out.print("Введіть кількість стовпців: ");
        int cols = scanner.nextInt();
        scanner.nextLine();

        int[][] matrix = new int[rows][cols];

        System.out.println("Введіть елементи рядків через пробіл:");

        for (int i = 0; i < rows; i++) {
            System.out.print("Рядок " + (i + 1) + ": ");
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");

            if (parts.length != cols) {
                System.out.println("Кількість елементів має бути " + cols + "! Повторіть введення.");
                i--;
                continue;
            }

            for (int j = 0; j < cols; j++) {
                try {
                    matrix[i][j] = Integer.parseInt(parts[j]);
                } catch (NumberFormatException e) {
                    System.out.println("Введіть тільки числа!");
                    i--;
                    break;
                }
            }
        }

        System.out.println("\nПочатковий масив:");
        printMatrix(matrix);

        Arrays.sort(matrix, Comparator.comparingInt(Task3::rowSum));

        System.out.println("\nВідсортований масив (за зростанням суми рядків):");
        printMatrix(matrix);
    }

    public static int rowSum(int[] row) {
        int sum = 0;
        for (int value : row) sum += value;
        return sum;
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%4d ", value);
            }
            System.out.println();
        }
    }
}
