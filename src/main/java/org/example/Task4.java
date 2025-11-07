package org.example;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double result = 0;
        boolean firstInput = true;
        int base = 10;

        Pattern pattern = Pattern.compile(
                "^\\s*(?:([-0-9A-Fa-f]+)\\s*)?([+\\-*/^])\\s*([-0-9A-Fa-f]+)\\s*$"
        );

        System.out.println("Використання:");
        System.out.println("  a oper b   — наприклад, 2 + 3 або A * 10");
        System.out.println("  base N    — змінити систему числення (2, 8, 10, 16)");
        System.out.println("  exit      — завершити роботу");
        System.out.println("Поточна система числення: " + base);

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            // команда для зміни системи числення
            if (input.toLowerCase().startsWith("base")) {
                try {
                    base = Integer.parseInt(input.replaceAll("\\D+", ""));
                    if (base != 2 && base != 8 && base != 10 && base != 16) {
                        System.out.println("Дозволені тільки 2, 8, 10 або 16!");
                    } else {
                        System.out.println("Система числення змінена на " + base);
                    }
                } catch (Exception e) {
                    System.out.println("Невірна команда. Використовуйте: base 2 | 8 | 10 | 16");
                }
                continue;
            }

            Matcher matcher = pattern.matcher(input);

            if (!matcher.matches()) {
                System.out.println("Невірний формат виразу!");
                continue;
            }

            String aStr = matcher.group(1);
            String op = matcher.group(2);
            String bStr = matcher.group(3);

            double a, b;

            try {
                if (aStr == null) {
                    if (firstInput) {
                        System.out.println("Спочатку введіть перше значення!");
                        continue;
                    }
                    a = result;
                } else {
                    a = Integer.parseInt(aStr, base);
                    firstInput = false;
                }
                b = Integer.parseInt(bStr, base);
            } catch (NumberFormatException e) {
                System.out.println("Неможливо перетворити числа для системи " + base);
                continue;
            }

            switch (op) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                case "/":
                    if (b == 0) {
                        System.out.println("Ділення на нуль!");
                        continue;
                    }
                    result = a / b; break;
                case "^": result = Math.pow(a, b); break;
                default:
                    System.out.println("Невідома операція!");
                    continue;
            }

            String output = switch (base) {
                case 2 -> Long.toBinaryString((long) result);
                case 8 -> Long.toOctalString((long) result);
                case 16 -> Long.toHexString((long) result).toUpperCase();
                default -> String.valueOf(result);
            };

            System.out.println("= " + output + "  (у системі " + base + ")");
        }

        scanner.close();
    }
}
