package main.basicprograms;
import java.util.Scanner;

public class calculator {
        static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("NO 1: ");
            double a = sc.nextDouble();

            System.out.print("NO 2: ");
            double b = sc.nextDouble();

            System.out.print("(+, -, *, /): ");
            char op = sc.next().charAt(0);

            switch (op) {

                case '+':
                    System.out.println("Result: " + (a + b));
                    break;

                case '-':
                    System.out.println("Result: " + (a - b));
                    break;

                case '*':
                    System.out.println("Result: " + (a * b));
                    break;

                case '/':
                    if (b != 0) {
                        System.out.println("Result: " + (a / b));
                    } else {
                        System.out.println("Cannot divide by zero");
                    }
                    break;

                default:
                    System.out.println("Invalid operator");
            }

            sc.close();
        }
    }

