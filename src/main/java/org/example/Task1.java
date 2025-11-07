package org.example;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double result = 0;
        boolean firstInput = true;

        Pattern pattern = Pattern.compile(
                "^\\s*(?:(-?\\d+(?:\\.\\d+)?)\\s*)?([+\\-*/^])\\s*(-?\\d+(?:\\.\\d+)?)\\s*$"
        );

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            Matcher matcher = pattern.matcher(input);

            if (!matcher.matches()) {
                System.out.println("Invalid input. Try again!");
                continue;
            }

            double a, b;
            String op;

            if (matcher.group(1) == null) {
                if (firstInput) {
                    System.out.println("You must enter the first number first!");
                    continue;
                }
                a = result;
            } else {
                a = Double.parseDouble(matcher.group(1));
                firstInput = false;
            }

            op = matcher.group(2);
            b = Double.parseDouble(matcher.group(3));

            switch (op) {
                case "+":
                    result = a + b;
                    break;
                case "-":
                    result = a - b;
                    break;
                case "*":
                    result = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        System.out.println("Division by zero!");
                        continue;
                    }
                    result = a / b;
                    break;
                case "^":
                    result = Math.pow(a, b);
                    break;
                default:
                    System.out.println("Unknown operator!");
                    continue;
            }

            System.out.println(result);
        }

        scanner.close();
    }
}
